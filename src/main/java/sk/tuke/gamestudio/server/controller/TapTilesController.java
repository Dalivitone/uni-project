package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.WebApplicationContext;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.kpi.kp.taptiles.core.Board;
import sk.tuke.kpi.kp.taptiles.core.GameScore;
import sk.tuke.kpi.kp.taptiles.core.GameState;
import sk.tuke.kpi.kp.taptiles.core.Tile;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller
@Scope(WebApplicationContext.SCOPE_SESSION)
public class TapTilesController {
    private static final String GAME = "TapTiles";
    private Board board;
    private final GameScore score = new GameScore();
    private GameState state = GameState.PLAYING;
    private String player = "Guest";
    private Tile firstPick;

    @Autowired
    private ScoreService   scoreService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private RatingService  ratingService;

    @PostConstruct
    private void init() {
        board = new Board(6);
    }

    @RequestMapping("/taptiles")
    public String taptiles(@RequestParam(value="command", required=false) String command,
                           @RequestParam(value="r1",      required=false) Integer r1,
                           @RequestParam(value="c1",      required=false) Integer c1,
                           @RequestParam(value="name",    required=false) String name,
                           @RequestParam(value="size",    required=false) Integer size,
                           HttpSession session,
                           Model model) {
        if(name != null && !name.isBlank()) {
            player = name;
            session.setAttribute("player", player);
        }
        Object sessionPlayer = session.getAttribute("player");
        if(sessionPlayer != null) player = sessionPlayer.toString();
        if("new".equals(command)) {
            int boardSize;
            if(size != null && size >= 4 && size <= 8 && size % 2 == 0) {
                boardSize = size;
            } else {
                boardSize = board.getSize();
            }
            board  = new Board(boardSize);
            state  = GameState.PLAYING;
            firstPick = null;
            score.reset();
        }
        if("pick".equals(command) && r1 != null && c1 != null && state == GameState.PLAYING) {
            Tile clicked = board.getTile(r1, c1);
            if(firstPick == null) {
                if(!clicked.isRemoved()) {
                    firstPick = clicked;
                }
            } else {
                boolean goodPair = board.isPairable(firstPick, clicked);
                if(goodPair) {
                    board.remove(firstPick, clicked);
                }
                score.update(goodPair);
                firstPick = null;
                if(board.isWon()) {
                    state = GameState.WON;
                } else if(!board.hasMoves())   {
                    state = GameState.LOST;
                }
                if(state == GameState.WON && sessionPlayer != null) {
                    scoreService.addScore(new Score(GAME, player, score.getScore(), new Date()));
                }
            }
        }
        model.addAttribute("boardHtml", getHtmlBoard());
        model.addAttribute("score",     score.getScore());
        model.addAttribute("state",     state);
        model.addAttribute("possible",  board.countPossiblePairs());
        model.addAttribute("topScores", scoreService.getTopScores(GAME));
        model.addAttribute("comments",  commentService.getComments(GAME));
        model.addAttribute("avgRating", ratingService.getAverageRating(GAME));
        model.addAttribute("myRating",  ratingService.getRating(GAME, player));
        model.addAttribute("player",    player);
        return "taptiles";
    }

    @PostMapping("/taptiles/comment")
    public String addComment(@RequestParam String message, HttpSession session) {
        if (session.getAttribute("player") != null)
            commentService.addComment(new Comment(player, GAME, message, new Date()));
        return "redirect:/taptiles";
    }

    @PostMapping("/taptiles/rate")
    public String rate(@RequestParam int value, HttpSession session) {
        if (session.getAttribute("player") != null)
            ratingService.setRating(new Rating(player, GAME, value, new Date()));
        return "redirect:/taptiles";
    }

    private String getHtmlBoard() {
        StringBuilder sb = new StringBuilder("<div class='board'>");
        for(int r = 0; r < board.getSize(); r++) {
            sb.append("<div class='row'>");
            for(int c = 0; c < board.getSize(); c++) {
                Tile t = board.getTile(r + 1, c + 1);
                String cl = t.isRemoved() ? "removed"
                        : t.isFree()    ? "free" : "blocked";
                if(t == firstPick) {
                    cl += " selected";
                }
                sb.append("<span class='tile ").append(cl)
                        .append("' onclick=\"location.href='/taptiles?command=pick&r1=")
                        .append(t.getRow()).append("&c1=").append(t.getCol()).append("';\">")
                        .append(t.isRemoved() ? "" : t.getSymbol())
                        .append("</span>");
            }
            sb.append("</div>");
        }
        sb.append("</div>");
        return sb.toString();
    }
}