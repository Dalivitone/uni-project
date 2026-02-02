package sk.tuke.kpi.kp.taptiles;

import sk.tuke.gamestudio.service.*;
import sk.tuke.kpi.kp.taptiles.consoleui.Menu;



public class TapTiles {
    public static void main(String[] args) {
        ScoreService scoreService = new ScoreServiceJDBC();
        CommentService commentService = new CommentServiceJDBC();
        RatingService ratingService = new RatingServiceJDBC();

        Menu menu = new Menu(scoreService, commentService, ratingService);
        menu.show();
    }
}
