package com.rubio.ifix.buys.buy.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "buys_details")
public class BuyDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "buy_id", nullable = false)
    private Buy buy;

    /*
    @Column(name = "product_id", nullable = false)
    private Long productid;
    */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;


    @Column(nullable = false, updatable = false)
    private Integer amount;

    @Column(name = "price_buy", precision = 10, scale = 2, nullable = false, updatable = false)
    private BigDecimal priceBuy;


}
