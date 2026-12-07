package view.api;

import controller.FacadeController;
import model.News;
import view.dto.CreateNewsRequest;
import view.dto.Mapper;
import view.dto.NewsItemDTO;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Path("/news")
public class NewsAPI {
    private final FacadeController facade = new FacadeController();
    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    // 1. Получить все новости
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllNews() {
        List<NewsItemDTO> dtos = facade.getAllNews().stream().map(Mapper::toDTO).collect(Collectors.toList());
        return Response.ok(dtos).build();
    }

    // 2. Получить одну новость
    @GET
    @Path("/item")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getNewsById(@QueryParam("id") int id) {
        News news = facade.getNewsById(id);
        if (news == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Новость с id=" + id + " не найдена\"}")
                    .build();
        }
        return Response.ok(Mapper.toDTO(news)).build();
    }

    // 3. Поиск по ключевым словам
    @GET
    @Path("/search")
    @Produces(MediaType.APPLICATION_JSON)
    public Response searchNews(@QueryParam("keyword") String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\":\"Keyword required\"}").build();
        }
        List<NewsItemDTO> dtos = facade.searchNewsByKeywords(keyword).stream().map(Mapper::toDTO).collect(Collectors.toList());
        return Response.ok(dtos).build();
    }

    // 4. Создать новость (СЮДА ВСТАВЛЯЕМ TRY-CATCH)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createNews(CreateNewsRequest req) {
        // Сначала стандартная валидация DTO (проверка на null от Bean Validation)
        Set<ConstraintViolation<CreateNewsRequest>> violations = validator.validate(req);
        if (!violations.isEmpty()) {
            String err = violations.stream().map(ConstraintViolation::getMessage).collect(Collectors.joining("; "));
            return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\":\"" + err + "\"}").build();
        }

        // А теперь наш блок try-catch для перехвата бизнес-ошибок из БО (News.java)
        try {
            News created = facade.addNews(req.getTitle(), req.getText(), req.getCategoryId());
            return Response.status(Response.Status.CREATED).entity(Mapper.toDTO(created)).build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            // Перехватываем бизнес-ошибки из БО (например, пустой заголовок при публикации)
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}
