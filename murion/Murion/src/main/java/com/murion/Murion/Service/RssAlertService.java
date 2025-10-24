package com.murion.Murion.Service;

import com.murion.Murion.Entity.RssAlert;
import com.murion.Murion.Repository.RssAlertRepository;
import com.rometools.rome.feed.synd.SyndEntry;
import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.net.URL;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RssAlertService {

    private final RssAlertRepository rssAlertRepository;

    private static final String RSS_URL = "https://filestore.fortinet.com/fortiguard/rss/outbreakalert.xml";

    public List<RssAlert> fetchAndSaveAlerts() {
        try{
            URL feedSource = new URL(RSS_URL);
            SyndFeedInput input = new SyndFeedInput();
            SyndFeed feed=input.build(new XmlReader(feedSource));

            List<RssAlert> alerts=feed.getEntries()
                    .stream()
                    .map(this::mapToEntity)
                    .collect(Collectors.toList());

            return rssAlertRepository.saveAll(alerts);
        } catch(Exception e)
        {
            e.printStackTrace();
            throw new RuntimeException("Failed to fetch RSS feed");
        }
    }

    private RssAlert mapToEntity(SyndEntry entry) {
        return RssAlert.builder()
                .title(entry.getTitle())
                .description(entry.getDescription() != null ? entry.getDescription().getValue() : "")
                .link(entry.getLink())
                .pubDate(entry.getPublishedDate() != null ? entry.getPublishedDate().toString() : "")
                .guid(entry.getUri())
                .build();
    }
}
