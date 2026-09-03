package br.pucpr;

import static br.pucpr.planet.PlanetType.*;
import static br.pucpr.planet.PlanetType.DWARF;
import static br.pucpr.planet.PlanetType.ICE;
import static br.pucpr.table.Theme.LIGHT;

import br.pucpr.planet.Planet;
import br.pucpr.planet.PlanetaColumns;
import br.pucpr.table.Table;
import br.pucpr.table.TableBuilder;
import br.pucpr.table.model.ColumnTableData;
import br.pucpr.user.*;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import br.pucpr.table.Pagination;
import br.pucpr.table.model.PaginatedTableData;


public class Main {
  public static void main(String[] args)
      throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
    final var usuarios = new ArrayList<User>();
    usuarios.add(
        new User(101L, "Carlos Eduardo de Souza", "carlos.souza@email.com", "12345678901"));
    usuarios.add(new User(102L, "Ana Maria Silva", "ana.silva@email.com", "98765432100"));
    usuarios.add(
        new User(103L, "João Pedro de Alcântara Bragança", "joao.pedro@email.com", "45678912345"));
    usuarios.add(new User(104L, "Mariana Costa", "marianacosta.email.com", "11122233344"));
    usuarios.add(new User(105L, "Lucas Mendes", "lucas@email.com", "12345"));
    usuarios.add(new User(106L, "", "beatriz@email.com", "55566677788"));

    System.out.println("IMPRIMINDO USUARIOS");
    System.out.println("-------------- 2-----");
    new Table(
            new ColumnTableData<>(
                usuarios, new IdColumn(), new CpfColumn(), new EmailColumn(), new NameColumn()),
            LIGHT,
            true)
        .print();

    final var planetas = new ArrayList<Planet>();
    planetas.add(new Planet("Mercúrio", 4879, 57_910_000L, ROCK));
    planetas.add(new Planet("Vênus", 12104, 108_200_000L, ROCK));
    planetas.add(new Planet("Terra", 12756, 149_600_000L, ROCK));
    planetas.add(new Planet("Marte", 6792, 227_940_000L, ROCK));
    planetas.add(new Planet("Júpiter", 142984, 778_330_000L, GAS));
    planetas.add(new Planet("Saturno", 120536, 1_429_400_000L, GAS));
    planetas.add(new Planet("Urano", 51118, 2_870_990_000L, ICE));
    planetas.add(new Planet("Netuno", 49528, 4_504_300_000L, ICE));
    planetas.add(new Planet("Plutão", 2376, 5_906_380_000L, DWARF));

    System.out.println();
    System.out.println("USUARIOS PAGINADOS");
    System.out.println("------------------");

    var userData =
            new ColumnTableData<>(
                    usuarios,
                    new IdColumn(),
                    new CpfColumn(),
                    new EmailColumn(),
                    new NameColumn());

    var pagination = new Pagination(userData, 2);

    var paginatedTable = new Table(pagination.data(), LIGHT, true);


    System.out.println("Página " + (pagination.page() + 1) + " de " + pagination.totalPages());
    paginatedTable.print();


    pagination.next();
    System.out.println("Página " + (pagination.page() + 1) + " de " + pagination.totalPages());
    paginatedTable.print();


    pagination.next();
    System.out.println("Página " + (pagination.page() + 1) + " de " + pagination.totalPages());
    paginatedTable.print();

    pagination.previous();

    System.out.println(
            "Voltando para página " + (pagination.page() + 1) + " de " + pagination.totalPages());

    paginatedTable.print();

    pagination.first();

    System.out.println(
            "Primeira página: " + (pagination.page() + 1) + " de " + pagination.totalPages());

    paginatedTable.print();

    pagination.last();

    System.out.println(
            "Última página: " + (pagination.page() + 1) + " de " + pagination.totalPages());

    paginatedTable.print();


  }


}
