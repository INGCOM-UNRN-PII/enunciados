package ar.unrn;

import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.*;

/**
 * Tests de reglas de arquitectura usando ArchUnit.
 * Automatiza las reglas de la cursada definidas en reglas.md.
 */
public class ReglasArquitecturaTest {

    private static JavaClasses CLASSES;

    @BeforeAll
    public static void importarClases() {
        CLASSES = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_JARS)
                .importPackages("ar.unrn");
    }

    /**
     * Regla 0x0001: Los nombres de las clases van en CamelloCase.
     */
    @Test
    public void regla0x0001NombresDeClasesEnCamelloCase() {
        ArchRule rule = classes()
                .should().haveSimpleNameMatching("^[A-Z][a-zA-Z0-9]*$")
                .allowEmptyShould(true)
                .because("[0x0001] Los nombres de las clases van en CamelloCase");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x0004: Los nombres de los métodos van en dromedarioCase.
     * Ignora métodos de tests que tienen su propia convención (0x4003).
     */
    @Test
    public void regla0x0004NombresDeMetodosEnDromedarioCase() {
        ArchRule rule = methods()
                .should().haveNameMatching("^[a-z][a-zA-Z0-9]*$")
                .allowEmptyShould(true)
                .because("[0x0004] Los nombres de los métodos van en dromedarioCase");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x0005: Las constantes van en mayúsculas con SNAKE_CASE.
     */
    @Test
    public void regla0x0005NombresDeConstantesEnSnakeCase() {
        ArchRule rule = fields()
                .that().areStatic().and().areFinal()
                .should().haveNameMatching("^[A-Z][A-Z0-9_]*$")
                .allowEmptyShould(true)
                .because("[0x0005] Las constantes van en mayúsculas con SNAKE_CASE");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x0006A: Nomenclatura de interfaces según su propósito (-able o -or/-er).
     */
    @Test
    public void regla0x0006ANomenclaturaInterfaces() {
        ArchRule rule = classes()
                .that().areInterfaces()
                .should(new ArchCondition<JavaClass>("seguir la convención -able o -or/-er") {
                    @Override
                    public void check(JavaClass item, ConditionEvents events) {
                        String name = item.getSimpleName();
                        if (!name.endsWith("able") && !name.endsWith("or") && !name.endsWith("er")) {
                            events.add(SimpleConditionEvent.violated(item,
                                    String.format("Interfaz %s no termina en -able, -or o -er", name)));
                        }
                    }
                })
                .allowEmptyShould(true)
                .because("[0x0006A] Interfaces deben indicar su propósito en el nombre");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x0007: Identificadores booleanos deben usar prefijos interrogativos.
     */
    @Test
    public void regla0x0007IdentificadoresBooleanosConPrefijos() {
        ArchRule fieldRule = fields()
                .that().haveRawType(boolean.class).or().haveRawType(Boolean.class)
                .should().haveNameMatching("^(es|is|tiene|has|puede|can|esta|should|necesita|needs)[A-Z].*")
                .allowEmptyShould(true);

        ArchRule methodRule = methods()
                .that().haveRawReturnType(boolean.class).or().haveRawReturnType(Boolean.class)
                .should().haveNameMatching("^(es|is|tiene|has|puede|can|esta|should|necesita|needs)[A-Z].*")
                .allowEmptyShould(true);

        fieldRule.check(CLASSES);
        methodRule.check(CLASSES);
    }

    /**
     * Regla 0x2001: Los atributos deben ser private (encapsulamiento).
     * Exceptúa constantes (static final).
     */
    @Test
    public void regla0x2001AtributosDebenSerPrivados() {
        ArchRule rule = fields()
                .that().areNotStatic().or().areNotFinal()
                .should().bePrivate()
                .allowEmptyShould(true)
                .because("[0x2001] Los atributos deben ser private para asegurar el encapsulamiento");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x2003: Los paquetes deben comenzar en ar.unrn e ir en minúsculas.
     */
    @Test
    public void regla0x2003PaquetesComienzanConArUnrn() {
        ArchRule rule = classes()
                .should().resideInAPackage("ar.unrn..")
                .allowEmptyShould(true)
                .because("[0x2003] Los paquetes deben seguir la estructura institucional");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x200D: Las clases deben tener una única responsabilidad (SRP).
     * Se usa una heurística de máximo 20 miembros declarados por clase.
     */
    @Test
    public void regla0x200DUnaSolaResponsabilidad() {
        ArchRule rule = classes()
                .that().areNotInterfaces()
                .should(new ArchCondition<JavaClass>("tener máximo 20 miembros (debatible)") {
                    @Override
                    public void check(JavaClass item, ConditionEvents events) {
                        int count = item.getMembers().size();
                        if (count > 20) {
                            events.add(SimpleConditionEvent.violated(item,
                                    String.format("Clase %s tiene %d miembros (máximo 20)", item.getName(), count)));
                        }
                    }
                })
                .allowEmptyShould(true)
                .because("[0x200D] Las clases deben ser pequeñas y enfocadas, pero lo podemos discutir");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x6002: No usar la API de Streams (restricción pedagógica).
     */
    @Test
    public void regla0x6002NoUsarStreams() {
        ArchRule rule = noClasses()
                .should().dependOnClassesThat().resideInAnyPackage("java.util.stream..")
                .allowEmptyShould(true)
                .because("[0x6002] El uso de Streams no está permitido en esta etapa del curso");

        rule.check(CLASSES);
    }

    /**
     * Regla 0x6000: No usar expresiones lambda o interfaces funcionales.
     */
    @Test
    public void regla0x6000NoUsarProgramacionFuncional() {
        ArchRule rule = noClasses()
                .should().dependOnClassesThat().resideInAnyPackage("java.util.function..")
                .allowEmptyShould(true)
                .because("[0x6000/0x6003] El uso de programación funcional no está permitido");

        rule.check(CLASSES);
    }
}
