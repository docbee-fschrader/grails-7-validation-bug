package com.example

class Child {

    String text

    static belongsTo = [parent: Parent]

    static constraints = {
        text validator: { val, obj ->
            if (val == 'invalid') {
                return ['invalidText']
            }
        }
    }
}
