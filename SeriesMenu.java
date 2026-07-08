package com.mycompany.justflix.main;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 *
 * @author sethu
 */

// handles the display and navigation for the series menus
public class SeriesMenu {
    private List<Series> latestSeries;
    private int seriesCount;
    private Scanner breezy;
    
    // this will initialise the list of latest series
    public SeriesMenu(){
        this.breezy = new Scanner(System.in);
        this.seriesCount = 16;
        startSeries();
    }
    
    // this will initialise the list with 15 latest series
    private void startSeries(){
        latestSeries = new ArrayList<>();
        
        // this adds 15 latest series from 2024 to 2025
        latestSeries.add(new Series("S01", "Teen Wolf", "16+", 22, 2500000, 45000000));
         latestSeries.add(new Series("S02", "The SandMan", "16+", 12, 3500000, 55000000));
          latestSeries.add(new Series("S03", "Shadow And Bone", "13+", 8, 1800000, 35000000));
           latestSeries.add(new Series("S04", "Wolf Blood", "18+", 13, 2100000, 38000000));
            latestSeries.add(new Series("S05", "Vampire Diaries", "15+", 24, 2200000, 37000000));
              latestSeries.add(new Series("S06", "The Seven Deadly Sins", "16+", 14, 1900000, 33000000));
                latestSeries.add(new Series("S07", "Teen Wolf 2", "16+", 24, 2600000, 46000000));
               latestSeries.add(new Series("S08", "Lucifer", "16+", 16, 2500000, 45000000));
              latestSeries.add(new Series("S09", "The Last Guardian", "16+", 14, 3100000, 52000000));
             latestSeries.add(new Series("S10", "Lucifer Returns", "18+", 13, 2300000, 39000000));
            latestSeries.add(new Series("S11", "The Originals", "16+", 12, 1700000, 31000000));
           latestSeries.add(new Series("S12", "Legacy", "16+", 8, 2400000, 41000000));
          latestSeries.add(new Series("S13", "Suits", "14+", 20, 2600000, 52000000));
         latestSeries.add(new Series("S14", "Six Of Crows", "16+", 26, 3300000, 56000000));
        latestSeries.add(new Series("S15", "Devil May Cry", "14+", 10, 2000000, 36000000));
    }
    
    // displays the main menu with the series list
    public void displayMenu(){
        boolean exit = false;
        
        while (!exit){
            System.out.println("\n=============================");
            System.out.println("       Latest Series Menu");
            System.out.println("=============================");
            System.out.println("\n" + latestSeries.size() + " Series Log");
            System.out.println("-------------------------------");
            
            // this displays all the series with numbering system
            for (int i = 0; i < latestSeries.size(); i++){
                System.out.println((i + 1) + ". " + latestSeries.get(i));
            }
            
            // displays the menu options
            System.out.println("\nOptions:");
            System.out.println("1. View series details");
            System.out.println("2. Search series by ID");
            System.out.println("3. Add new series");
            System.out.println("4. Update existing series");
            System.out.println("5. Delete series");
            System.out.println("6. View series report");
            System.out.println("7. Refresh list");
            System.out.println("8. Logout");
            System.out.println("9. Exit Application");
            System.out.print("\nEnter your choice (1-9): ");
        
            String choice = breezy.nextLine();
        
            switch (choice){
                case "1":
                    seriesDetails();
                    break;
                case "2":
                    searchSeriesById();
                    break;
                case "3":
                    addNewSeries();
                    break;
                case "4":
                    updateSeries();
                    break;
                case "5":
                    deleteSeries();
                    break;
                case "6":
                    seriesReport();
                    break;
                case "7":
                    System.out.println("List refreshed!");
                    break;
                case "8":
                    System.out.println("Logging out...");
                    exit = true;
                    break;
                case "9":
                    System.out.println("Thanks for using JustFlix. Bte Bye!!!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Incorrect choice. Please try again!");
            }
        }
    }
    
    // Delete series
    private void deleteSeries(){
        System.out.println("\n==========================================");
        System.out.println("           Delete Series");
        System.out.println("==========================================");
        
        System.out.println("Enter series Id To DELETE");
        String deleteId = breezy.nextLine().trim().toUpperCase();
        
        Series seriesToDelete = findSeriesById(deleteId);
        
        if (seriesToDelete ==null){
            System.out.println("Check the Id and please try again");
            System.out.println("\nPress enter to continue...");
            breezy.nextLine();
            return;
        }
        
        System.out.println("\nSeries to be removed.");
        displaySeriesDetails(seriesToDelete);
        
        // confirm the delete
        System.out.print("\n Are you sure you want to delete the series (yes/no?)");
        String confirm = breezy.nextLine().trim().toLowerCase();
        
        if (confirm.equals("yes") || confirm.equals("y")){
            latestSeries.remove(seriesToDelete);
            System.out.println("\n Success: Series '" + seriesToDelete.getSeriesName()+ 
                    "'(ID:" + seriesToDelete.getSeriesId() + ") has been deleted!");
            System.out.println("Total series remaining: " + latestSeries.size());
        }else {
            System.out.println("\nDelete has been cancelled");
        }
        
        System.out.println("\nPress enter to continue");
        breezy.nextLine();
    }
    
    // Series Report
    private void seriesReport(){
        System.out.println("\n==========================================");
        System.out.println("           Series Report");
        System.out.println("==========================================");
        
        if (latestSeries.isEmpty()){
            System.out.print("no series available in the catalog");
            System.out.println("\nPress enter to continue....");
            breezy.nextLine();
            return;
        }
        
        // calculate report 
        int totalSeries = latestSeries.size();
        int totalEpisodes = 0;
        long totalViews = 0;
        long totalLikes = 0;
        
        Series mostLiked = latestSeries.get(0);
        Series mostViewed = latestSeries.get(0);
        
        Map<String, Integer> ageRateCount = new HashMap<>();
        
            for (Series series : latestSeries){
                totalEpisodes += series.getNumberOfEpisodes();
                totalViews += series.getTotalViews();
                totalLikes += series.getTotalLikes();
                
                // find the most likes series
            if (series.getTotalLikes() > mostLiked.getTotalLikes()){
                mostLiked = series;
            }
            
               // find the most viewed series
               if (series.getTotalViews() > mostViewed.getTotalLikes()){
                mostViewed = series;
            }
               
               // count the ratings of the age
               String ageRate = series.getSeriesAge();
               ageRateCount.put(ageRate, ageRateCount.getOrDefault(ageRate,0) + 1);
    }
            
            double averageEngagement = totalViews > 0 ? ((double) totalLikes / totalViews) * 100 : 0;
        
            // display the report
            // Display report
        System.out.println(" Overview");
        System.out.println("================================================");
        System.out.println("Total Series: " + totalSeries);
        System.out.println("Total Episodes: " + totalEpisodes);
        System.out.println("Total Views: " + formatNumber((int) totalViews) + " 👁️");
        System.out.println("Total Likes: " + formatNumber((int) totalLikes) + " ❤️");
        System.out.printf("Average Engagement Rate: %.1f%%\n", averageEngagement);
        
        System.out.println("\n Most watched Series");
        System.out.println("================================================");
        System.out.println("Most Liked: " + mostLiked.getSeriesName() + 
                 " (" + formatNumber(mostLiked.getTotalLikes()) + "❤️");
        
        System.out.println("Most Viewed: " + mostViewed.getSeriesName() + 
               "(" + formatNumber(mostViewed.getTotalViews()) + "👁)" );
        
        System.out.println("\n Series By Age");
        System.out.println("================================================");
        for (Map.Entry<String, Integer> entry : ageRateCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " series");
        
        }
        System.out.println("\n Detailed Series List");
        System.out.println("================================================");
        for (int i = 0; i < latestSeries.size(); i++) {
            Series series = latestSeries.get(i);
            double engagement = series.getTotalViews() > 0 ? 
                ((double) series.getTotalLikes() / series.getTotalViews()) * 100 : 0;
            
            System.out.printf("%d. %s | %s | Ep: %d | 👁️%s | ❤️%s | Eng: %.1f%%\n",
                i + 1,
                series.getSeriesId(),
                series.getSeriesName(),
                series.getNumberOfEpisodes(),
                formatNumber(series.getTotalViews()),
                formatNumber(series.getTotalLikes()),
                engagement
            );
        }
        
        System.out.println("\n=================================================");
        System.out.println("            End Report");
        System.out.println("===================================================");
        System.out.println("\nPress enter To continue...");
        breezy.nextLine();
    }
    
    // creating a search series by ID
    private void searchSeriesById(){
        System.out.println("\n==========================================");
        System.out.println("           Search Series By ID");
        System.out.println("==========================================");
             
        System.out.print("Enter series ID to search (example, S01): ");
        String searchId = breezy.nextLine().trim().toUpperCase();
             
        Series foundSeries = findSeriesById(searchId);
             
        if (foundSeries != null){
            System.out.println("\n✅ Series Found!");
            displaySeriesDetails(foundSeries);
        } else {
            System.out.println("\nError: No series has been found with ID: " + searchId);
            System.out.println("Please check the ID and try again");
        }
             
        System.out.println("\nPress Enter To Continue...");
        breezy.nextLine();
    }
        
    // Update Series
    private void updateSeries(){
        System.out.println("\n==========================================");
        System.out.println("             Update Series");
        System.out.println("==========================================");
             
        System.out.print("Enter series ID to update (example, S01): ");
        String updateId = breezy.nextLine().trim().toUpperCase();
             
        Series seriesToUpdate = findSeriesById(updateId);
             
        if (seriesToUpdate == null){
            System.out.println("\n Error: No series with that ID: " + updateId);
            System.out.println("Please check the ID and try again.");
            System.out.println("\nPress Enter To Continue...");
            breezy.nextLine();
            return;
        }
             
        System.out.println("\n✅ Series found! Current details:");
        displaySeriesDetails(seriesToUpdate);
        
        System.out.println("\n================================================");
        System.out.println("          UPDATE SERIES DETAILS");
        System.out.println("================================================");
        System.out.println("Enter new values (press Enter to keep current value)");
                
        // Update Series Name
        System.out.print("\nCurrent Series Name: " + seriesToUpdate.getSeriesName());
        System.out.print("\nEnter New Series Name: ");
        String newName = breezy.nextLine().trim();
        if (!newName.isEmpty()) {
            seriesToUpdate.setSeriesName(newName);
        }
            
        // Update Age Restriction
        System.out.print("\nCurrent Age Restriction: " + seriesToUpdate.getSeriesAge());
        System.out.print("\nEnter New Age Restriction (2-18, press Enter to keep current): ");
        String newAgeInput = breezy.nextLine().trim();
        if (!newAgeInput.isEmpty()) {
            String newAge = getValidAgeRestriction(newAgeInput);
            seriesToUpdate.setSeriesAge(newAge + "+");
        }
            
        // Update number of episodes
        System.out.print("\nCurrent Episodes: " + seriesToUpdate.getNumberOfEpisodes());
        System.out.print("\nEnter New Number of Episodes (press Enter to keep current): ");
        String newEpisodesInput = breezy.nextLine().trim();
        if (!newEpisodesInput.isEmpty()){
            try {
                int newEpisodes = Integer.parseInt(newEpisodesInput);
                seriesToUpdate.setNumberOfEpisodes(newEpisodes);
            } catch (NumberFormatException e){
                System.out.println(" Error: Invalid number. Episodes not updated.");
            }
        }
                
        System.out.println("\n✅ SUCCESS: Series details updated successfully!");
        System.out.println("\nUpdated Series Details:");
        displaySeriesDetails(seriesToUpdate);
        
        System.out.println("\nPress Enter to continue...");
        breezy.nextLine();
    }
        
    private Series findSeriesById(String seriesId){
        for (Series series : latestSeries){
            if (series.getSeriesId().equalsIgnoreCase(seriesId)){
                return series;
            }
        }
        return null;
    }
    
    // Display series details in a formatted way
    private void displaySeriesDetails(Series series) {
        System.out.println("\n================================================");
        System.out.println("              Series Details");
        System.out.println("================================================");
        System.out.println("ID: " + series.getSeriesId());
        System.out.println("Title: " + series.getSeriesName());
        System.out.println("Age Rating: " + series.getSeriesAge());
        System.out.println("Episodes: " + series.getNumberOfEpisodes());
        System.out.println("Total Views: " + formatNumber(series.getTotalViews()) + " 👁️");
        System.out.println("Total Likes: " + formatNumber(series.getTotalLikes()) + " ❤️");
        System.out.println("Engagement Rate: " + calculateEngagementRate(series) + "%");
        System.out.println("Status: Currently Airing");
        System.out.println("Average Rating: ★★★★☆ (4.3/5)");
        System.out.println("================================================");
    }
        
    private void addNewSeries(){
        System.out.println("\n========================================");
        System.out.println("           Add New Series");
        System.out.println("========================================");
            
        String seriesId = generateSeriesId();
        System.out.println("Generated Series ID: " + seriesId);
            
        System.out.print("Enter Series Name: ");
        String seriesName = breezy.nextLine().trim();
            
        // get the valid age restriction (2-18)
        String seriesAge = getValidAgeRestriction();
            
        // get the number of episodes
        int numberOfEpisodes = getValidNumber("Enter the number of episodes: ");
            
        // get the total views
        int totalViews = getValidNumber("Enter number of views: ");
            
        // get the total Likes 
        int totalLikes = getValidNumber("Enter number of likes: ");

        // Create new series
        Series newSeries = new Series(seriesId, seriesName, seriesAge + "+", numberOfEpisodes,
            totalLikes, totalViews);
        latestSeries.add(newSeries);
            
        // success message
        System.out.println("\n✅ SUCCESS: Series details have been successfully saved!");
        System.out.println(" Series added to database: " + seriesId);
        System.out.println(" Total series in catalog: " + latestSeries.size());
        System.out.println("\nPress Enter To Continue...");
        breezy.nextLine();
    }
        
    // validate the age restriction input
    private String getValidAgeRestriction(){
        return getValidAgeRestriction("");
    }
    
    private String getValidAgeRestriction(String actualInput){
        int age = 0;
        boolean validAge = false;
        String input = actualInput;
            
        while (!validAge){
            if (input.isEmpty()){
                System.out.print("Enter an Age Restriction (2-18): ");
                input = breezy.nextLine().trim();
            }
                
            try {
                age = Integer.parseInt(input);
                if (age >= 2 && age <= 18){
                    validAge = true;
                } else {
                    System.out.println(" ERROR: Age must be between 2 and 18.");
                    input = "";
                }
            } catch (NumberFormatException e){
                System.out.println(" Error: Only numbers are allowed");
                input = "";
            }
        }
        return String.valueOf(age);
    }
        
    // get the valid number input from user
    private int getValidNumber(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = breezy.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" ERROR: Please enter a valid number.");
            }
        }
    }
        
    private String generateSeriesId(){
        String id = String.format("S%02d", seriesCount); // Changed to %02d for 2-digit format
        seriesCount++;
        return id;
    }
    
    private void seriesDetails(){
        System.out.print("\nEnter the series number to view details (1-" + latestSeries.size() + "): ");
        
        try {
            int seriesNumber = Integer.parseInt(breezy.nextLine());
            if (seriesNumber >= 1 && seriesNumber <= latestSeries.size()){
                Series selectedSeries = latestSeries.get(seriesNumber - 1);
                displaySeriesDetails(selectedSeries);
                System.out.println("\nPress Enter to continue...");
                breezy.nextLine();
            } else {
                System.out.println("Incorrect series number. Please try again (1-" + latestSeries.size() + ").");
            }
        } catch (NumberFormatException e){
            System.out.println("Please enter a valid number");
        }
    }
    
    private String formatNumber(int number){
        if (number >= 1000000){
            return String.format("%.1fM", number / 1000000.0);
        } else if (number >= 1000){
            return String.format("%.1fK", number / 1000.0); 
        } else {
            return String.valueOf(number);
        }
    }
    
    // calculate the engagement rate
    private double calculateEngagementRate(Series series){
        if (series.getTotalViews() == 0)
            return 0.0;
        double rate = ((double) series.getTotalLikes() / series.getTotalViews()) * 100; // Added missing parenthesis
        return Math.round(rate * 10.0) / 10.0;
    }
    
    // Close scanner
    public void closeScanner(){
        if (breezy != null){
            breezy.close();
        }
    }
}


