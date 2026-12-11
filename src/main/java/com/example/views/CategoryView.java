package com.example.views;

import com.example.data.Category;
import com.example.data.CategoryRepository;
import com.example.data.SupplyRepository;

import com.vaadin.copilot.shaded.kotlin.it.unimi.dsi.fastutil.bytes.V;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.RolesAllowed;

// Listausnäkymä
@Route(value = "categories", layout = MainLayout.class)
@PageTitle("Kategoriat | DiaKaappi")
@RolesAllowed("ADMIN")
public class CategoryView extends VerticalLayout {


    // Repo tietokantaa varten
    private final CategoryRepository categoryRepository;

    // Kategorian tarvikkeet
    private final SupplyRepository supplyRepository;

    // Näyttäminen taulukossa
    private final Grid<Category> grid = new Grid<>(Category.class, false);

    // Lomake
    private final TextField name = new TextField("Kategorian nimi");
    private final TextField description = new TextField("Kuvaus");
    private final TextField shortName = new TextField("Lyhyt nimi");
    private final TextField color = new TextField("Tunnusväri");
    private final IntegerField displayOrder =
            new IntegerField("Näyttöjärjestys");

    // Painikkeet
    private final Button newButton = new Button("Uusi kategoria");
    private final Button saveButton = new Button("Tallenna");
    private final Button deleteButton = new Button("Poista");

    // Yhdistäminen entiteettiin
    private final BeanValidationBinder<Category> binder =
            new BeanValidationBinder<>(Category.class);

    private Category selectedCategory;

    // Konstruktori
    public CategoryView(CategoryRepository categoryRepository, SupplyRepository supplyRepository) {

        this.categoryRepository = categoryRepository;
        this.supplyRepository = supplyRepository;

        // Otsikko ja sarakkeet
        H1 title = new H1("Kategoriat");

        grid.addColumn(Category::getName)
                .setHeader("Kategoria");

        grid.addColumn(Category::getDescription)
                .setHeader("Kuvaus");

        grid.addColumn(Category::getShortName)
                .setHeader("Lyhyt nimi");

        grid.addColumn(Category::getColor)
                .setHeader("Tunnusväri");

        grid.addColumn(Category::getDisplayOrder)
                .setHeader("Näyttöjärjestys");


        // Koko, lomake ja painikkeet
        setSizeFull();
        grid.setSizeFull();

        FormLayout form = new FormLayout();
        form.add(name, description, shortName, color, displayOrder);

        HorizontalLayout buttons = new HorizontalLayout(
                newButton, saveButton, deleteButton);

        // Yhsitetään entiteettiin
        binder.bindInstanceFields(this);

        // Painikkeiden toiminta
        newButton.addClickListener(event -> newCategory());
        saveButton.addClickListener(event -> saveCategory());
        deleteButton.addClickListener(event -> deleteCategory());

        // Kategorian valinta
        grid.asSingleSelect().addValueChangeListener(event -> {
            if (event.getValue() != null) {
                selectedCategory = event.getValue();
                binder.readBean(selectedCategory);
                deleteButton.setEnabled(true);
            }
        });

        add(title, form, buttons, grid);

        refreshGrid();
        newCategory();
    }

    // Taulukon päivittäminen
    private void refreshGrid() {
        grid.setItems(categoryRepository.findAll());
    }

    // TYhjennys
    private void newCategory() {

        grid.deselectAll();
        selectedCategory = new Category();
        binder.readBean(selectedCategory);

        deleteButton.setEnabled(false);
    }

    // Tallentaminen
    private void saveCategory() {
        if (binder.writeBeanIfValid(selectedCategory)) {
            categoryRepository.save(selectedCategory);
            refreshGrid();
            newCategory();

            Notification.show("Kategoria tallennettu");

        } else {
            Notification.show("Tarkista lomakkeen tiedot");
        }
    }


    // Poistaminen
    private void deleteCategory() {
        if (selectedCategory != null && selectedCategory.getId() != null) {

            if (supplyRepository.existsByCategory_Id(
                    selectedCategory.getId())) {

                Notification.show("Kategoriassa on vielä hoitotarvikkeita");
                return;
            }

            categoryRepository.delete(selectedCategory);
            refreshGrid();
            newCategory();

            Notification.show("Kategoria poistettu");
        }
    }

    }
