package ws;

import java.sql.SQLException;
import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

import dao.ArticleDao;
import model.Article;

@Path("/services")
public class MyService {

    private ArticleDao artdao = new ArticleDao();

    // Test 1 : /services/message?code=Ahlem
    @Path("/message")
    @GET
    public String print(@QueryParam("code") String code) {
        return "Bonjour " + code;
    }

    // Test 2 : /services/message/Ahlem
    @Path("/message/{code}")
    @GET
    public String print1(@PathParam("code") String code) {
        return "Bonsoir " + code;
    }

    // 1) insertXML : recoit un Article en XML
    @Path("/article")
    @POST
    @Consumes(MediaType.APPLICATION_XML)
    public void insertXML(Article art) throws SQLException {
        artdao.insertArticle(art);
    }

    // 2) searchJSON : cherche par code, renvoie JSON
    @Path("/article/{code}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Article searchJSON(@PathParam("code") int code) throws SQLException {
        return artdao.searchArticle(code);
    }

    // 3) searchAll : liste en JSON
    @Path("/articles")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Article> searchAll() throws SQLException {
        return artdao.getAllArticles();
    }

    // 4) editJSON : modifie, JSON en entree et en sortie
    @Path("/article")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Article editJSON(Article art) throws SQLException {
        artdao.updateArticle(art);
        return artdao.searchArticle(art.getCode());
    }

    // 5) deleteXML : supprime, recoit un Article en XML
    @Path("/article")
    @DELETE
    @Consumes(MediaType.APPLICATION_XML)
    public void deleteXML(Article art) throws SQLException {
        artdao.deleteArticle(art.getCode());
    }
}