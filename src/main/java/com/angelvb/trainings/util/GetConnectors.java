package com.angelvb.trainings.util;

import com.angelvb.trainings.model.Connector;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class GetConnectors {

    public static final List<Connector> connectors = new ArrayList<>(Arrays.asList(
        Connector.builder().word("and").translation("y").build(),
        Connector.builder().word("but").translation("pero").build(),
        Connector.builder().word("or").translation("o").build(),
        Connector.builder().word("because").translation("porque").build(),
        Connector.builder().word("although").translation("aunque").build(),
        Connector.builder().word("however").translation("sin embargo").build(),
        Connector.builder().word("therefore").translation("por lo tanto").build(),
        Connector.builder().word("meanwhile").translation("mientras tanto").build(),
        Connector.builder().word("furthermore").translation("además").build(),
        Connector.builder().word("moreover").translation("más aún").build(),
        Connector.builder().word("in addition").translation("además").build(),
        Connector.builder().word("on the other hand").translation("por otro lado").build(),
        Connector.builder().word("consequently").translation("como consecuencia").build(),
        Connector.builder().word("thus").translation("así").build(),
        Connector.builder().word("for example").translation("por ejemplo").build(),
        Connector.builder().word("in contrast").translation("en contraste").build(),
        Connector.builder().word("similarly").translation("de manera similar").build(),
        Connector.builder().word("nevertheless").translation("sin embargo").build(),
        Connector.builder().word("despite").translation("a pesar de").build(),
        Connector.builder().word("in conclusion").translation("en conclusión").build()
    ));
}
