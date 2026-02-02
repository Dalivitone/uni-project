package ServiceTests;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.server.GameStudioServer;
import sk.tuke.gamestudio.service.CommentService;
import static org.junit.Assert.*;

import java.util.Date;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = GameStudioServer.class)
public class CommentServiceJPATest {
    @Autowired
    private CommentService commentService;

    @Before
    public void setUp() {
        commentService.reset();
    }

    @Test
    public void testAddAndGetComment() {
        Date date1 = new Date(100000L);
        Date date2 = new Date(200000L);
        Comment comment1 = new Comment("name", "TapTiles", "nah", date1);
        Comment comment2 = new Comment("someone", "TapTiles", "sucks", date2);
        commentService.addComment(comment1);
        commentService.addComment(comment2);
        List<Comment> comments = commentService.getComments("TapTiles");
        assertEquals(2, comments.size());
        assertEquals("someone", comments.get(0).getPlayer());
        assertEquals("name", comments.get(1).getPlayer());
    }

    @Test
    public void testResetComment() {
        Comment comment = new Comment("sigma", "TapTiles", "fortnite", new Date());
        commentService.addComment(comment);
        assertFalse("Comments list should not be empty", commentService.getComments("TapTiles").isEmpty());
        commentService.reset();
        assertTrue("Comments list should be empty after reset", commentService.getComments("TapTiles").isEmpty());
    }
}
