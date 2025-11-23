/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cea_bibliografico_flujoautores;

import Application.AutorService;
import infraestructure.AutorRepositoryJDBC;
import infraestructure.DatabaseConfig;
import Adapters.FlujoAutores;

public class CEA_Bibliografico_FlujoAutores {

    public static void main(String[] args) {

    var conn = DatabaseConfig.getConnection();
var repo = new AutorRepositoryJDBC(conn);
var service = new AutorService(repo);

var flujo = new FlujoAutores(service);
flujo.iniciarFlujo();

    }
 }
