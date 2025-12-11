package com.rajput.journalApp.scheduler;

import com.rajput.journalApp.Enums.Sentiment;
import com.rajput.journalApp.Repository.UserRepositoryImpl;
import com.rajput.journalApp.Service.EmailService;
import com.rajput.journalApp.cache.AppCache;
import com.rajput.journalApp.entity.JournalEntry;
import com.rajput.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UserScheduler {

    @Autowired
    private UserRepositoryImpl userRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private AppCache appCache;

//    @Scheduled(cron = "*/1 * * * *")
    public void fetchUsersAndSendsaMail() {
        List<User> users = userRepository.getUserforSA();
        for(User user: users) {
            List<JournalEntry> journalEntries = user.getJournalEntries();
            List<Sentiment> sentiments = journalEntries.stream().filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS))).map(x -> x.getSentiment()).collect(Collectors.toList());
            Map<Sentiment, Integer> SentimentsCount = new HashMap<>();
            for(Sentiment sentiment: sentiments) {
                if(sentiment != null) {
                    SentimentsCount.put(sentiment, SentimentsCount.getOrDefault(sentiment, 0) + 1);
                }
            }
            Sentiment mostfreqSentiment = null;
            int maxCount = 0;
            for(Map.Entry<Sentiment, Integer> entry : SentimentsCount.entrySet()) {
                if(entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    mostfreqSentiment = entry.getKey();
                }
            }
            if(mostfreqSentiment != null) {
                emailService.sendEmail(user.getEmail(), "Sentiment for last 7 days", mostfreqSentiment.toString());
            }
        }
    }

//    @Scheduled(cron = "0 0 7 *  *")
    public void clearCache() {
        appCache.init();
    }

}
