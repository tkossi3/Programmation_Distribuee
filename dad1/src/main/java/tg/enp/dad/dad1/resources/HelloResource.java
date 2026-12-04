/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.dad1.resources;

import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.POST;

/**
 *
 * @author tkossi
 */
@Path("/hello")
public class HelloResource {
    
    @POST
    public String saluer(@FormParam("n") String nom, @FormParam("p") String prenom,
            @HeaderParam("User-Agent") String client) {
        return "Bonjour " + nom + " " + prenom + ", je suis Kossivi Tine. Clent = " +
                client + ".";
    }
    
}
