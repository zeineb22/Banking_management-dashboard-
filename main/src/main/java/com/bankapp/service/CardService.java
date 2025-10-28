package com.bankapp.service;
import com.bankapp.Dto.CardResponseDTO;
import com.bankapp.Dto.CardUpdateDTO;
import com.bankapp.model.Card;
import com.bankapp.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;


    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    public Card getCardById(Long id) {
        return cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));
    }
    // Ajouter une nouvelle carte
    public void createCard(Card card) {
        cardRepository.save(card);
    }

    // Désactiver une carte
    public void deactivateCard(String cardNumber) {
        Card card = cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new RuntimeException("Card not found with card number: " + cardNumber));

        card.setActive(false);
        cardRepository.save(card);
    }

    // Supprimer une carte
    public void deleteCard(Long id) {
        cardRepository.deleteById(id);
    }


    // Mettre à jour une carte
    public void updateCard(Long id, CardUpdateDTO cardUpdateDTO) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Card not found"));

        if (cardUpdateDTO.getCardType() != null) {
            card.setCardType(cardUpdateDTO.getCardType());
        }
        if (cardUpdateDTO.getExpiryDate() != null) {
            card.setExpiryDate(cardUpdateDTO.getExpiryDate());
        }
        card.setActive(cardUpdateDTO.isActive());
        cardRepository.save(card);
    }

    // Mapper Card vers CardResponseDTO
    private CardResponseDTO mapToResponseDTO(Card card) {
        return new CardResponseDTO(
                card.getId(),
                card.getCardNumber(),
                card.getClient().getFirstName() + " " + card.getClient().getLastName(),
                card.getCardType(),
                card.getExpiryDate(),
                card.isActive(),
                card.getCreatedAt()
        );
    }
}