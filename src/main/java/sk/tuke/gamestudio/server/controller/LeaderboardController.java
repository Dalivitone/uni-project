package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.ScoreService;

import java.util.List;

@Controller
public class LeaderboardController {

    private static final String GAME = "TapTiles";

    @Autowired
    private ScoreService scoreService;

    @RequestMapping("/halloffame")
    public String hallOfFame(Model model) {
        List<Score> scores = scoreService.getTopScores(GAME);
        model.addAttribute("scores", scores);
        return "halloffame";
    }
}
