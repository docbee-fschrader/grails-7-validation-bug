package com.example

class Example {

    String text

    static constraints = {
        text validator: { val, obj ->
            if (val == 'invalid') {
                return ['invalidText']
            }
        }
    }
}
