databaseChangeLog = {

    changeSet(author: "FelixSchrader (generated)", id: "1765286333497-1") {
        createSequence(cacheSize: "1", cycle: "false", dataType: "bigint", incrementBy: "1", maxValue: "9223372036854775807", minValue: "1", sequenceName: "hibernate_sequence", startValue: "1")
    }

    changeSet(author: "FelixSchrader (generated)", id: "1765286333497-2") {
        createTable(tableName: "child") {
            column(name: "id", type: "BIGINT") {
                constraints(nullable: "false", primaryKey: "true", primaryKeyName: "child_pkey")
            }

            column(name: "version", type: "BIGINT") {
                constraints(nullable: "false")
            }

            column(name: "text", type: "VARCHAR(255)") {
                constraints(nullable: "false")
            }

            column(name: "parent_id", type: "BIGINT") {
                constraints(nullable: "false")
            }
        }
    }

    changeSet(author: "FelixSchrader (generated)", id: "1765286333497-3") {
        createTable(tableName: "parent") {
            column(name: "id", type: "BIGINT") {
                constraints(nullable: "false", primaryKey: "true", primaryKeyName: "parent_pkey")
            }

            column(name: "version", type: "BIGINT") {
                constraints(nullable: "false")
            }

            column(name: "text", type: "VARCHAR(255)") {
                constraints(nullable: "false")
            }
        }
    }

    changeSet(author: "FelixSchrader (generated)", id: "1765286333497-4") {
        addForeignKeyConstraint(baseColumnNames: "parent_id", baseTableName: "child", constraintName: "fk7dag1cncltpyhoc2mbwka356h", deferrable: "false", initiallyDeferred: "false", onDelete: "NO ACTION", onUpdate: "NO ACTION", referencedColumnNames: "id", referencedTableName: "parent", validate: "true")
    }
}
