```mermaid
classDiagram
    direction LR

    class Exporter {
        <<interface>>
        +export(String content)
    }
    class PDFExporter {
        +export(String content)
    }
    class JSONExporter {
        +export(String content)
    }
    Exporter <|-- PDFExporter
    Exporter <|-- JSONExporter
    class Report {
        <<abstract>>
        #Exporter exporter
        #Report(Exporter exporter)
        +generate()
    }
    class SalesReport {
        +SalesReport(Exporter exporter)
        +generate()
    }
    class InventoryReport {
        +InventoryReport(Exporter exporter)
        +generate()
    }
    Report --> Exporter
    Report <|-- SalesReport
    Report <|-- InventoryReport
```