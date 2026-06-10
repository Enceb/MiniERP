package com.sneakerstock.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class TicketGenerator {

    public static void generarTicket(

            String cliente,

            String producto,

            int cantidad,

            double total

    ){

        try{

            String nombreArchivo =

                    "ticket_" +
                            System.currentTimeMillis() +
                            ".txt";

            FileWriter writer =
                    new FileWriter(nombreArchivo);

            writer.write(
                    "========= MINI ERP =========\n"
            );

            writer.write(
                    "Fecha: " +
                            LocalDateTime.now() +
                            "\n\n"
            );

            writer.write(
                    "Cliente: " +
                            cliente +
                            "\n"
            );

            writer.write(
                    "Producto: " +
                            producto +
                            "\n"
            );

            writer.write(
                    "Cantidad: " +
                            cantidad +
                            "\n"
            );

            writer.write(
                    "Total: " +
                            total +
                            " €\n\n"
            );

            writer.write(
                    "Gracias por su compra"
            );

            writer.close();

            System.out.println(
                    "Ticket generado correctamente"
            );

        }

        catch(IOException e){

            e.printStackTrace();

        }

    }

}