package sk.tuke.kpi.kp.taptiles.consoleui;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.ScoreException;
import sk.tuke.gamestudio.service.ScoreService;

import java.util.List;
import java.util.Scanner;
@Component
public class Menu {
    private Scanner scanner;
    @Autowired
    private ScoreService scoreService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private RatingService ratingService;

    public Menu(ScoreService scoreService, CommentService commentService, RatingService ratingService) {
        this.scanner = new Scanner(System.in);
        this.scoreService = scoreService;
        this.commentService = commentService;
        this.ratingService = ratingService;
    }

    public void show() {
        while(true) {
            System.out.println("--- Menu ---");
            System.out.println("1) Play TapTiles");
            System.out.println("2) Show scores");
            System.out.println("3) Show comments");
            System.out.println("4) Show average rating");
            System.out.println("6) Exit");
            String input = scanner.nextLine();
            if(input.equals("1")) {
                initializeGame();
            } else if(input.equals("2")) {
                showTopScores();
            } else if(input.equals("3")) {
                showComments();
            } else if(input.equals("4")) {
                showAverageRating();
            } else if(input.equals("6")) {
                break;
            }
        }
    }

    private void initializeGame() {
        System.out.println("--- TapTiles ---");
        System.out.println("Enter your name: ");
        String playerName = scanner.nextLine();
        System.out.println("Enter the size of the board: ");
        int size = Integer.valueOf(scanner.nextLine());
        if(size % 2 != 0) {
            System.out.println("Adjusting the size to an even number.");
            size++;
        }
        ConsoleUI console = new ConsoleUI(scoreService, commentService, ratingService);
        console.play(playerName, size);
    }

    private void showTopScores() {
        try {
            List<Score> topScores = scoreService.getTopScores("TapTiles");
            System.out.println("\nTop 10 Scores");
            for(int i = 0; i < topScores.size(); i++) {
                Score s = topScores.get(i);
                System.out.println((i + 1) + ") " + s.getPlayer() + " - " + s.getPoints() + " points (" + s.getPlayedOnDate() + ")");
            }
        } catch(ScoreException e) {
            System.err.println("Failed to retrieve top scores: " + e.getMessage());
        }
    }

    private void showComments() {
        try {
            List<Comment> comments = commentService.getComments("TapTiles");
            System.out.println("\nComments");
            if(comments.isEmpty()) {
                System.out.println("No comments yet.");
            } else {
                for(Comment comment : comments) {
                    System.out.println(comment.getPlayer() + ": " + comment.getComment() + " (" + comment.getCommentDate() + ")");
                }
            }
        } catch(Exception e) {
            System.err.println("Failed to retrieve comments: " + e.getMessage());
        }
    }

    private void showAverageRating() {
        try {
            int avgRating = ratingService.getAverageRating("TapTiles");
            System.out.println("Average rating: " + avgRating);
        } catch(Exception e) {
            System.err.println("Failed to retrieve average rating: " + e.getMessage());
        }
    }
}
