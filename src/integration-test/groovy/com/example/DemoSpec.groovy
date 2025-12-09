package com.example
import grails.plugin.geb.ContainerGebSpec
import grails.testing.mixin.integration.Integration

/**
 * See https://grails.apache.org/docs/latest/guide/testing.html#functionalTesting and https://groovy.apache.org/geb/manual/current/
 * for more instructions on how to write functional tests with Grails and Geb.
 */
@Integration
class DemoSpec extends ContainerGebSpec {

    void 'create child without grails validation'() {
        when: 'create parent'
        Parent.withNewTransaction {
            Parent parent = new Parent()
            parent.text = 'parent'
            parent.save()
            Child child = new Child()
            child.text = 'invalid' // this would fail grails validation
            child.parent = parent
            child.save(validate: false) // skip grails validation (this works, grails validation is skipped)
        } // at the end of the transaction the grails validation is executed and fails for child

        and: 'query count'
        int parentCount = Parent.withNewTransaction {
            Parent.count()
        }
        int childCount = Child.withNewTransaction {
            Child.count()
        }

        then: 'there is one parent and one child'
        parentCount == 1
        childCount == 1 // this fails, because the grails validation is executed at the end of the transaction
    }
}
