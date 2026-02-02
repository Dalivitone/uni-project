package ServiceTests;

import org.junit.Before;
import org.junit.Test;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.CommentServiceJDBC;

import java.util.Date;

import static org.junit.Assert.*;

public class CommentServiceTest {
    private CommentService commentService;

    @Before
    public void setUp() {
        commentService = new CommentServiceJDBC();
        commentService.reset();
    }

   @Test
   public void testAddComment() {
       Comment comment1 = new Comment("player", "game", "comment", new Date());
       commentService.addComment(comment1);
       Comment comment2 = new Comment("player1", "game", "comment", new Date());
       commentService.addComment(comment2);
       assertEquals(2, commentService.getComments("game").size());
       commentService.reset();
   }

    @Test
    public void testNoComment() {
        assertEquals(0, commentService.getComments("game").size());
    }
}
