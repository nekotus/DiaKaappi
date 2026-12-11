package com.example.views;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.auth.AnonymousAllowed;

import javax.swing.*;
import java.text.Normalizer;

//Etusivu
@Route(value = "", layout = MainLayout.class)
@PageTitle("Etusivu | DiaKaappi")
@AnonymousAllowed
public class HomeView extends VerticalLayout {

    //Konstruktori
    public HomeView() {

        // Etusivun tyyli
        addClassName("home-view");


        H1 title = new H1("Tervetuloa käyttämään DiaKaappia!");

        Paragraph description = new Paragraph(
                "DiaKaappi on diabeteksen hoitotarvikkeiden " + "hallintaan tarkoitettu sovellus.");


        // Kortin asettelu
        FormLayout cards = new FormLayout();

        // Kortin tyyli
        cards.addClassName("home-cards");

        // Eri kokoisillä näytöillä
        cards.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1),
                new FormLayout.ResponsiveStep("600px", 2)
        );

        //Etusivun kortti
        cards.add(
                createCard(
                        "Hoitotarvikkeet",
                        "Lisää, muokkaa ja tarkastele tarvikkeita",
                        VaadinIcon.PACKAGE, SupplyView.class),

                createCard(

                        "Tarvikkeiden lisätiedot",
                        "Hallitse tarvikkeiden tarkempia tietoja",
                        VaadinIcon.CLIPBOARD_TEXT, SupplyDetailsView.class),

                createCard(

                        "Tarvikkeiden kategoriat",
                        "Järjestä tarvikkeet eri kategorioihin",
                        VaadinIcon.FOLDER, CategoryView.class),

                createCard(

                        "Haku",
                        "Etsi tarvikkeita eri hakuehdoin",
                        VaadinIcon.SEARCH, SearchView.class)

        );
        cards.setWidthFull();

        add(title, description, cards);
    }

    // Yksittäisen kortin luominen
    private VerticalLayout createCard(
            String title,
            String description,
            VaadinIcon icon,
            Class<? extends com.vaadin.flow.component.Component> view) {

        // sisältö
        Icon cardIcon = icon.create();
        cardIcon.getStyle().set("color", "var(--dia-dark-pink)");
        cardIcon.getStyle().set("width", "32px");
        cardIcon.getStyle().set("height", "32px");
        H2 cardTitle = new H2(title);
        Paragraph cardDescription = new Paragraph(description);
        RouterLink link = new RouterLink("Siirry näkymään", view);

        //Rakenne
        VerticalLayout card = new VerticalLayout();
        card.addClassName("dia-card");
        card.add(cardIcon, cardTitle, cardDescription, link);

        //ulkoasu

        card.setWidthFull();
        return card;


    }

    }
