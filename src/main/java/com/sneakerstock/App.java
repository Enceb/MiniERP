package com.sneakerstock;

import com.sneakerstock.database.DatabaseInitializer;
import com.sneakerstock.view.LoginWindow;

public class App {

    public static void main(String[] args) {

        DatabaseInitializer
                .inicializarBaseDeDatos();

        new LoginWindow();

    }

}