package com.example.mediacontentapp;

import com.example.mediacontentapp.models.NewsItem;
import java.util.ArrayList;
import java.util.List;

public class DataSource {

    public static List<NewsItem> newsList = new ArrayList<>();
    public static List<NewsItem> bookmarkList = new ArrayList<>();

    public static void init() {
        if (!newsList.isEmpty()) return;

        newsList.add(new NewsItem(
                "T1 claims World 2026 Trophy for a 4-peat.",
                "T1 has proven yet again why they are the best team in the world, beating Gen G in 3-2 reverse sweep silver scrapes Bo5 in the grand finals stage of Worlds.",
                "E-Sports", "img_e-sports_1"));

        newsList.add(new NewsItem(
                "LeBron James breaks NBA record",
                "LeBron James surpassed another all-time NBA record last night, recording his 40,000th career point in a stunning performance against the Golden State Warriors.",
                "Basketball", "img_basketball_1"));

        newsList.add(new NewsItem(
                "US-Iran War Update",
                "In light of recent events, Trump has been blocking ship/vessels containing oil barrels in the Strait of Hormuz, in an attempt to retaliate against Iran",
                "News", "img_news_1"));

        newsList.add(new NewsItem(
                "SEN eliminated from VCT Masters Santiago.",
                "An unexpected upset! SEN has been eliminated from the VCT Masters by none other than Pacific's number 1 seed PRX in a dominating fashion resulting in a 3-0 in favor of PRX.",
                "E-Sports", "img_e-sports_2"));

        newsList.add(new NewsItem(
                "NBA Finals preview",
                "The NBA Finals are set to begin this weekend as the Boston Celtics face off against the Oklahoma City Thunder in what promises to be a thrilling championship series.",
                "Basketball", "img_basketball_2"));

        newsList.add(new NewsItem(
                "Australia's Melbourne Airport as one of the best in the World",
                "Featured on ABC News were the list of the best airports in the world. Melbourne was determined to be the best airport in Australia.",
                "News", "img_news_2"));

        newsList.add(new NewsItem(
                "OG reveals their new roster for the 2026 mid-season Champions League",
                "OG has made bold moves recently and has focused on strengthening their individual prowess. They have signed Ana and Topson to be their P1 and P3. Will we see an incredible comeback for the organisation this tournament?",
                "E-Sports", "img_e-sports_3"));

        newsList.add(new NewsItem(
                "Stephen Curry sets three-point record",
                "Stephen Curry broke his own NBA three-point record last night, hitting 14 three-pointers in a single game during the Warriors clash with the Denver Nuggets.",
                "Basketball", "img_basketball_3"));
    }
}