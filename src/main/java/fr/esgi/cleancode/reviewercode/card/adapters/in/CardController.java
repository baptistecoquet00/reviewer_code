package fr.esgi.cleancode.reviewercode.card.adapters.in;

import fr.esgi.cleancode.reviewercode.card.application.CreateCard;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {

    private final CreateCard createCard;

    public CardController(CreateCard createCard) {
        this.createCard = createCard;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponse createCard(@RequestBody CardRequest request) {
        return CardResponse.from(createCard.handle(request.toCommand()));
    }
}
