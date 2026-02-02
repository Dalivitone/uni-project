package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.ScoreService;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {
    private static final String GAME = "TapTiles";

    @Autowired
    private ScoreService scoreService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private RatingService ratingService;

    @RequestMapping("/home")
    public String home(Model model) {
        try {
            List<Score> scores = scoreService.getTopScores(GAME);
            model.addAttribute("topScores", scores);
            int gamesPlayed = 0;
            if(scores.size() > 0) {
                gamesPlayed = scores.size();
            }
            model.addAttribute("gamesPlayed", gamesPlayed);
            List<Comment> allComments = commentService.getComments(GAME);
            List<Comment> recentComments = new ArrayList<>();
            int commentsToShow = Math.min(3, allComments.size());
            for(int i = 0; i < commentsToShow; i++) {
                recentComments.add(allComments.get(i));
            }
            model.addAttribute("recentComments", recentComments);
            int avgRating = ratingService.getAverageRating(GAME);
            model.addAttribute("avgRating", avgRating);
        } catch (Exception e) {}
        return "home";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, HttpSession session) {
        session.setAttribute("player", username);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("player");
        return "redirect:/home";
    }
}