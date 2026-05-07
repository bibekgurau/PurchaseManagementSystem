package com.example.demo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;

public class PurchaseSystemGUI extends Application {

    private PurchaseSystem system = new PurchaseSystem();
    private TextArea outputArea = new TextArea();

    @Override
    public void start(Stage stage) {

        system.loadAll();

        Label title = new Label("PURCHASE MANAGEMENT SYSTEM");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #1b5e20;");

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        StackPane wrapper = new StackPane(tabPane);
        wrapper.setAlignment(Pos.CENTER);

        tabPane.getTabs().addAll(
                supplierTab(),
                orderTab(),
                paymentTab()
        );

        outputArea.setEditable(false);
        outputArea.setPrefSize(500, 300);

        VBox root = new VBox(15, title, wrapper, outputArea);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #e3f2fd, #e8f5e9); -fx-padding: 20;");

        stage.setScene(new Scene(root, 950, 650));
        stage.setTitle("Purchase System");
        stage.show();
    }

    //ALERTS
    private void error(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).show();
    }

    private void success(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }

    //SAFE INPUT
    private boolean empty(TextField f) {
        return f.getText() == null || f.getText().trim().isEmpty();
    }

    private int parseInt(TextField f, String name) {
        if (empty(f)) { error(name + " required"); return -1; }
        try { return Integer.parseInt(f.getText().trim()); }
        catch (Exception e) { error(name + " must be number"); return -1; }
    }

    private double parseDouble(TextField f, String name) {
        if (empty(f)) { error(name + " required"); return -1; }
        try { return Double.parseDouble(f.getText().trim()); }
        catch (Exception e) { error(name + " must be number"); return -1; }
    }

    //OUTPUT
    private void showOutput(Runnable r) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream old = System.out;

        System.setOut(ps);
        r.run();
        System.setOut(old);

        outputArea.setText(baos.toString());
    }

    //SUPPLIER TAB
    private Tab supplierTab() {

        GridPane g = new GridPane();
        g.setAlignment(Pos.CENTER);
        g.setHgap(10);
        g.setVgap(10);

        TextField id = new TextField();
        TextField name = new TextField();
        TextField phone = new TextField();

        Button add = new Button("Add");
        Button update = new Button("Update");
        Button delete = new Button("Delete");
        Button view = new Button("View All");
        Button search = new Button("Search");

        g.add(new Label("ID:"), 0, 0); g.add(id, 1, 0);
        g.add(new Label("Name:"), 0, 1); g.add(name, 1, 1);
        g.add(new Label("Phone:"), 0, 2); g.add(phone, 1, 2);

        HBox btn = new HBox(10, add, update, delete, view, search);
        btn.setAlignment(Pos.CENTER);
        g.add(btn, 0, 3, 2, 1);

        add.setOnAction(e -> {
            int i = parseInt(id, "Supplier ID");
            if (i == -1) return;
            system.addSupplier(new Supplier(i, name.getText(), phone.getText()));
            success("Supplier Added");
        });

        update.setOnAction(e -> {
            int i = parseInt(id, "Supplier ID");
            if (i == -1) return;
            system.updateSupplier(i, name.getText(), phone.getText());
            success("Supplier Updated");
        });

        delete.setOnAction(e -> {
            int i = parseInt(id, "Supplier ID");
            if (i == -1) return;
            system.deleteSupplier(i);
            success("Supplier Deleted");
        });

        view.setOnAction(e -> showOutput(system::showAllSuppliers));

        search.setOnAction(e -> {
            int i = parseInt(id, "Supplier ID");
            if (i == -1) return;
            showOutput(() -> system.searchSupplier(i));
        });

        return new Tab("Suppliers", new StackPane(g));
    }

    //ORDER TAB
    private Tab orderTab() {

        GridPane g = new GridPane();
        g.setAlignment(Pos.CENTER);
        g.setHgap(10);
        g.setVgap(10);

        TextField oid = new TextField();
        TextField sid = new TextField();
        TextField item = new TextField();
        TextField qty = new TextField();

        Button add = new Button("Add");
        Button delete = new Button("Delete");
        Button mark = new Button("Received");
        Button sort = new Button("Sort");
        Button view = new Button("View");

        g.add(new Label("Order ID:"), 0, 0); g.add(oid, 1, 0);
        g.add(new Label("Supplier ID:"), 0, 1); g.add(sid, 1, 1);
        g.add(new Label("Item:"), 0, 2); g.add(item, 1, 2);
        g.add(new Label("Qty:"), 0, 3); g.add(qty, 1, 3);

        HBox btn = new HBox(10, add, delete, mark, sort, view);
        btn.setAlignment(Pos.CENTER);
        g.add(btn, 0, 4, 2, 1);

        add.setOnAction(e -> {
            int o = parseInt(oid, "Order ID");
            int s = parseInt(sid, "Supplier ID");
            int q = parseInt(qty, "Qty");
            if (o == -1 || s == -1 || q == -1) return;

            system.addOrder(new Order(o, s, item.getText(), q, LocalDate.now()));
            success("Order Added");
        });

        delete.setOnAction(e -> {
            int o = parseInt(oid, "Order ID");
            if (o == -1) return;
            system.deleteOrder(o);
            success("Order Deleted");
        });

        mark.setOnAction(e -> {
            int o = parseInt(oid, "Order ID");
            if (o == -1) return;
            system.markOrderReceived(o);
            success("Marked Received");
        });

        sort.setOnAction(e -> showOutput(system::sortOrdersByDate));

        view.setOnAction(e -> showOutput(system::showAllOrders));

        return new Tab("Orders", new StackPane(g));
    }

    //PAYMENT TAB
    private Tab paymentTab() {

        GridPane g = new GridPane();
        g.setAlignment(Pos.CENTER);
        g.setHgap(10);
        g.setVgap(10);

        TextField pid = new TextField();
        TextField oid = new TextField();
        TextField amt = new TextField();

        Button add = new Button("Add");
        Button view = new Button("View");

        g.add(new Label("Payment ID:"), 0, 0); g.add(pid, 1, 0);
        g.add(new Label("Order ID:"), 0, 1); g.add(oid, 1, 1);
        g.add(new Label("Amount:"), 0, 2); g.add(amt, 1, 2);

        HBox btn = new HBox(10, add, view);
        btn.setAlignment(Pos.CENTER);
        g.add(btn, 0, 3, 2, 1);

        add.setOnAction(e -> {
            int p = parseInt(pid, "Payment ID");
            int o = parseInt(oid, "Order ID");
            double a = parseDouble(amt, "Amount");

            if (p == -1 || o == -1 || a == -1) return;

            system.addPayment(new Payment(p, o, a, LocalDate.now()));
            success("Payment Added");
        });

        view.setOnAction(e -> {
            int o = parseInt(oid, "Order ID");
            if (o == -1) return;
            showOutput(() -> system.showPaymentsForOrder(o));
        });

        return new Tab("Payments", new StackPane(g));
    }

    public static void main(String[] args) {
        launch();
    }
}