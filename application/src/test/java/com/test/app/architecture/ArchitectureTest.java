package com.test.app.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Configuration;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class ArchitectureTest {

    private static JavaClasses classes;

    @BeforeAll
    static void setup() {
        classes = new ClassFileImporter()
                .importPackages("com.test");
    }

    @Test
    void modulesShouldOnlyDependOnApiContracts() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("..order.internal..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..payment.internal..", "..inventory.internal..", "..customer.internal..");

        rule.check(classes);
    }

    @Test
    void paymentModuleShouldNotDependOnOrderInternals() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("..payment.internal..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..order.internal..", "..inventory.internal..", "..customer.internal..");

        rule.check(classes);
    }

    @Test
    void inventoryModuleShouldNotDependOnOtherInternals() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("..inventory.internal..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..order.internal..", "..payment.internal..", "..customer.internal..");

        rule.check(classes);
    }

    @Test
    void customerModuleShouldNotDependOnOtherInternals() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("..customer.internal..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..order.internal..", "..payment.internal..", "..inventory.internal..");

        rule.check(classes);
    }

    @Test
    void internalClassesShouldNotBePublic() {
        ArchRule rule = classes()
                .that().resideInAPackage("..internal..")
                .and().areNotAnnotatedWith(Configuration.class)
                .should().notBePublic();

        rule.check(classes);
    }

    @Test
    void onlyApiPackagesShouldBeAccessedFromOrderModule() {
        ArchRule rule = noClasses()
                .that().resideOutsideOfPackage("..order..")
                .should().dependOnClassesThat()
                .resideInAPackage("..order.internal..");

        rule.check(classes);
    }

    @Test
    void onlyApiPackagesShouldBeAccessedFromPaymentModule() {
        ArchRule rule = noClasses()
                .that().resideOutsideOfPackage("..payment..")
                .should().dependOnClassesThat()
                .resideInAPackage("..payment.internal..");

        rule.check(classes);
    }

    @Test
    void onlyApiPackagesShouldBeAccessedFromInventoryModule() {
        ArchRule rule = noClasses()
                .that().resideOutsideOfPackage("..inventory..")
                .should().dependOnClassesThat()
                .resideInAPackage("..inventory.internal..");

        rule.check(classes);
    }

    @Test
    void onlyApiPackagesShouldBeAccessedFromCustomerModule() {
        ArchRule rule = noClasses()
                .that().resideOutsideOfPackage("..customer..")
                .should().dependOnClassesThat()
                .resideInAPackage("..customer.internal..");

        rule.check(classes);
    }

    @Test
    void apiModulesShouldNotDependOnSpring() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("..api..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("org.springframework..");

        rule.check(classes);
    }
}
