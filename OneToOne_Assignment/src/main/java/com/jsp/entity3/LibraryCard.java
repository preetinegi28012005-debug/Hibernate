package com.jsp.entity3;

import javax.persistence.*;

@Entity
@Table(name = "library_card")
public class LibraryCard {

    @Id
    private int cardId;

    private String cardNumber;

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}
