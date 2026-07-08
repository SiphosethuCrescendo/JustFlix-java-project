/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.justflix.main;

/**
 *
 * @author sethu
 */

public class Series {
    public String seriesId;
    public String seriesName;
    public String seriesAge;
    public int totalLikes;
    public int totalViews;
    public int numberOfEpisodes;
    private String genre;
    private int yearReleased;
         
    
    
    
    public Series(String seriesId, String seriesName, String seriesAge,
            int numberOfEpisodes, int totalLikes, int totalViews){
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.numberOfEpisodes = numberOfEpisodes;
        this.totalLikes = totalLikes;
        this.totalViews =totalViews;
        
    }
    
    public Series(String title, String genre, int yearReleased){
        this.seriesName = title;
        this.genre = genre;
        this.yearReleased = yearReleased;
        // this will set default values for the other fields
        this.seriesId = "GEN" + yearReleased;
        this.seriesAge = "N/A";
        this.numberOfEpisodes = 0;
        this.totalLikes = 0;
        this.totalViews = 0;
        
    }        
        // this will return the formatted string of series with likes
        @Override
    public String toString() {
        // Check if we have the new format data (seriesId exists)
        if (seriesId != null && !seriesId.isEmpty()) {
            return String.format("ID: %s | %s (%s) | Episodes: %d | 👁️ %d | ❤️ %s",
                         seriesId, seriesName, seriesAge, numberOfEpisodes, 
                         totalViews, formatLikes(totalLikes));
        }else {
            // Fall back to the original format
            return seriesName + " (" + yearReleased + ") - " + genre;
        }
    }
        
        // formats likes count
        
        private String formatLikes(int likes){
            if (likes >= 1000000){
                return String.format("%.1fM", likes / 1000000.0);
            }else if (likes >= 1000){
                return String.format("%.1fK", likes / 1000.0);
            }else {
                return String.valueOf(likes);
            }
        }
        
        // Getters and Setters
        public String getSeriesId(){
            return seriesId;
        }
        public void setSeriesId(String seriesId){
            this.seriesId = seriesId;
        }
        
        public String getSeriesName(){
            return seriesName;
        }
        public void setSeriesName(String seriesName){
            this.seriesName = seriesName;
        }
        
        public int getNumberOfEpisodes(){
            return numberOfEpisodes;
        }
        public void setNumberOfEpisodes(int numberOfEpisodes){
            this.numberOfEpisodes = numberOfEpisodes;
        }
        
        public int getTotalLikes(){
            return totalLikes;
        }
        public void setTotalLikes(int totalLikes){
            this.totalLikes = totalLikes;
        }
        
        public int getTotalViews(){
            return totalViews;
        }
        public void  setTotalViews(int totalViews){
            this.totalViews = totalViews;
        }
        
        public String getSeriesAge(){
            return seriesAge;
        }
        public void  setSeriesAge(String seriesAge){
            this.seriesAge = seriesAge;
        }
     
}


