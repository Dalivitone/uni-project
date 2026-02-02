package sk.tuke.kpi.kp.taptiles.consoleui;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.ScoreException;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.kpi.kp.taptiles.core.Board;
import sk.tuke.kpi.kp.taptiles.core.GameState;
import sk.tuke.kpi.kp.taptiles.core.GameScore;
import sk.tuke.kpi.kp.taptiles.core.Tile;

import java.util.Date;
import java.util.Scanner;

@Component
public class ConsoleUI {
    private Board board;
    private GameScore score;
    private GameState state;
    private Scanner scanner;
    @Autowired
    private final ScoreService scoreService;
    @Autowired
    private final CommentService commentService;
    @Autowired
    private final RatingService ratingService;
    private String playerName;

    public ConsoleUI(ScoreService scoreService, CommentService commentService, RatingService ratingService) {
        this.scoreService = scoreService;
        this.commentService = commentService;
        this.ratingService = ratingService;
        this.score = new GameScore();
        this.state = GameState.PLAYING;
        this.scanner = new Scanner(System.in);
    }

    public void play(String playerName, int size) {
        this.playerName = playerName;
        this.state = GameState.PLAYING;
        board = new Board(size);
        while(state == GameState.PLAYING) {
            printText();
            String input = scanner.nextLine();
            handleInput(input);
            if(board.isWon()) {
                state = GameState.WON;
            } else if(!board.hasMoves()) {
                state = GameState.LOST;
            }
        }
        board.draw();
        if(state == GameState.WON) {
            System.out.println("Congratulations! You won!");
            saveScore(playerName);

        } else {
            System.out.println("Game over!");
        }
        System.out.println("Final score: " + score.getScore());
        System.out.println("Would you like to rate and leave a comment? (y/n)");
        String input = scanner.nextLine();
        if(input.equals("y")) {
            rating(playerName);
            setComment(playerName);
        }
    }

    private void printText() {
        board.draw();
        System.out.println("Score: " + score.getScore());
        System.out.println("Possible moves: " + board.countPossiblePairs());
        System.out.println("\nEnter the row and column of the tiles you want to remove: ");
        System.out.println("Enter 'q' to quit the game or 'r' to restart the game.");
    }

    private void handleInput(String input) {
        if(input.equals("q")) {
            state = GameState.LOST;
        } else if(input.equals("r")) {
            board = new Board(board.getSize());
            score.reset();
        } else {
            String[] parts = input.split(" ");
            if(parts.length == 4) {
                int row1 = Integer.valueOf(parts[0]);
                int col1 = Integer.valueOf(parts[1]);
                int row2 = Integer.valueOf(parts[2]);
                int col2 = Integer.valueOf(parts[3]);
                Tile tile1 = board.getTile(row1, col1);
                Tile tile2 = board.getTile(row2, col2);
                if(board.isPairable(tile1, tile2)) {
                    board.remove(tile1, tile2);
                    score.update(true);
                    System.out.println("Score: " + score.getScore());
                } else {
                    score.update(false);
                    System.out.println("Invalid pair!");
                }
            }
            if(board.isWon()) {
                state = GameState.WON;
            } else if(!board.hasMoves()) {
                state = GameState.LOST;
            }
        }
    }

    private void saveScore(String playerName) {
        Score finalScore = new Score("TapTiles", playerName, score.getScore(), new Date());
        try {
            scoreService.addScore(finalScore);
        } catch(ScoreException e) {
            System.err.println("Failed to save score: " + e.getMessage());
        }
    }

    private void rating(String playerName) {
        System.out.println("Enter your rating(1-5): ");
        int input = Integer.valueOf(scanner.nextLine());
        try {
            Rating rating = new Rating(playerName, "TapTiles", input, new Date());
            ratingService.setRating(rating);
        } catch(Exception e) {
            System.err.println("Failed to save rating: " + e.getMessage());
        }
    }

    private void setComment(String playerName) {
        System.out.println("Enter your comment: ");
        String input = scanner.nextLine();
        try {
            Comment comment = new Comment(playerName, "TapTiles", input, new Date());
            commentService.addComment(comment);
        } catch(Exception e) {
            System.err.println("Failed to save comment: " + e.getMessage());
        }
    }

}
