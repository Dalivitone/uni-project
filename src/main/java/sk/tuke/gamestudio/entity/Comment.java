package sk.tuke.gamestudio.entity;

import javax.persistence.Entity;
import javax.persistence.NamedQuery;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

@Entity
@NamedQuery(name = "Comment.getComments",
        query = "SELECT c FROM Comment c WHERE c.game = :game ORDER BY c.commentOn DESC")
@NamedQuery(name = "Comment.resetComments",
        query = "DELETE FROM Comment")
public class Comment implements Serializable {
    @Id
    @GeneratedValue
    private int ident;
    private String player;
    private String game;
    private String comment;
    private Date commentOn;

    public Comment(String player, String game, String comment, Date commentOn) {
        this.player = player;
        this.game = game;
        this.comment = comment;
        this.commentOn = commentOn;
    }

    public Comment() {
        this.commentOn = new Date();
    }

    public String getPlayer() {
        return player;
    }


    public String getGame() {
        return game;
    }


    public String getComment() {
        return comment;
    }


    public String getCommentDate() {
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy hh:mm:ss");
        return format.format(commentOn);
    }

    public Date getCommentOn() {
        return commentOn;
    }

    public int getIdent() {
        return ident;
    }

    public void setIdent(int ident) {
        this.ident = ident;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "player='" + this.player + '\'' +
                ", game='" + this.game + '\'' +
                ", comment='" + this.comment + '\'' +
                ", commentDate=" + this.commentOn +
                '}';
    }
}
