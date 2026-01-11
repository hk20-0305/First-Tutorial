package com.harish.journal.scheduler;

import com.harish.journal.cache.AppCache;
import com.harish.journal.entity.JournalEntry;
import com.harish.journal.entity.User;
import com.harish.journal.model.SentimentData;
import com.harish.journal.repository.UserRepoImpl;
import com.harish.journal.service.EmailService;
import com.harish.journal.service.SentimentAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class UserScheduler {

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepoImpl userRepo;

    @Autowired
    private SentimentAnalysisService sentimentAnalysisService;

    @Autowired
    private AppCache appCache;

    @Autowired
    private KafkaTemplate<String, SentimentData> kafkaTemplate;

    //  Every Sunday at 9 AM
    @Scheduled(cron = "0 0 9 * * SUN")
    public void fetchUserAndSendSaMail() {

        List<User> users = userRepo.getUserForSA();

        for (User user : users) {

            List<JournalEntry> journalEntries = user.getJournalEntries();

            //  Filter last 7 days entries
            List<JournalEntry> recentEntries = journalEntries.stream()
                    .filter(e -> e.getDate()
                            .isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS)))
                    .toList();

            //  Count sentiments
            Map<String, Integer> sentimentCounts = new HashMap<>();

            for (JournalEntry entry : recentEntries) {
                String sentiment = sentimentAnalysisService.getSentiment(entry.getContent());

                if (sentiment != null) {
                    sentimentCounts.put(
                            sentiment,
                            sentimentCounts.getOrDefault(sentiment, 0) + 1
                    );
                }
            }

            //  Find most frequent sentiment
            String mostFrequentSentiment = null;
            int maxCount = 0;

            for (Map.Entry<String, Integer> entry : sentimentCounts.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    mostFrequentSentiment = entry.getKey();
                }
            }

            //  Send mail if sentiment exists
            if (mostFrequentSentiment != null) {
                SentimentData sentimentData = SentimentData.builder().email(user.getEmail()).sentiment("Sentiment for last 7 days " + mostFrequentSentiment).build();
                try{
                    kafkaTemplate.send("weekly-sentiments", sentimentData.getEmail(), sentimentData);
                }catch (Exception e){
                    emailService.sendEmail(sentimentData.getEmail(), "Sentiment for previous week", sentimentData.getSentiment());  //if kafka failed
                }
            }
        }
    }

    // Clear & reload app cache every Sunday
    @Scheduled(cron = "0 0 9 * * SUN")
    public void clearAppCache() {
        appCache.init();
    }
}
