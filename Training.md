<!--
 ___ _            _ _    _ _    __
/ __(_)_ __  _ __| (_)__(_) |_ /_/
\__ \ | '  \| '_ \ | / _| |  _/ -_)
|___/_|_|_|_| .__/_|_\__|_|\__\___|
            |_| 
-->
![Logo](https://platform.simplicite.io/logos/standard/logo250.png)
* * *

`Training` module definition
============================

`TrnClient` business object definition
--------------------------------------



### Fields

| Name                                                         | Type                                     | Required | Updatable | Personal | Description                                                                      |
|--------------------------------------------------------------|------------------------------------------|----------|-----------|----------|----------------------------------------------------------------------------------|
| `trnCliFirstName`                                            | char(100)                                | yes*     | yes       |          | -                                                                                |
| `trnCliLastName`                                             | char(100)                                | yes*     | yes       |          | -                                                                                |
| `trnCliEmail`                                                | email(100)                               |          | yes       |          | -                                                                                |
| `trnCliTelephone`                                            | phone(100)                               |          | yes       |          | -                                                                                |
| `trnCliAddress`                                              | text(100)                                |          | yes       |          | -                                                                                |

`TrnOrder` business object definition
-------------------------------------



### Fields

| Name                                                         | Type                                     | Required | Updatable | Personal | Description                                                                      |
|--------------------------------------------------------------|------------------------------------------|----------|-----------|----------|----------------------------------------------------------------------------------|
| `trnOrdNumber`                                               | int(100)                                 | yes*     | yes       |          | -                                                                                |
| `trnOrdQuantity`                                             | char(100)                                | yes      | yes       |          | -                                                                                |
| `trnOrdDate`                                                 | date                                     |          | yes       |          | -                                                                                |

`TrnProduct` business object definition
---------------------------------------



### Fields

| Name                                                         | Type                                     | Required | Updatable | Personal | Description                                                                      |
|--------------------------------------------------------------|------------------------------------------|----------|-----------|----------|----------------------------------------------------------------------------------|
| `trnPrdReference`                                            | char(100)                                | yes*     | yes       |          | -                                                                                |
| `trnPrdPrice`                                                | float(100, 2)                            | yes      | yes       |          | -                                                                                |
| `trnPrdStock`                                                | int(100)                                 | yes      | yes       |          | -                                                                                |
| `trnPrdName`                                                 | char(100)                                |          | yes       |          | -                                                                                |
| `trnPrdDescription`                                          | text(100)                                |          | yes       |          | -                                                                                |
| `trnPrdPhoto`                                                | image                                    |          | yes       |          | -                                                                                |

`TrnSupplier` business object definition
----------------------------------------



### Fields

| Name                                                         | Type                                     | Required | Updatable | Personal | Description                                                                      |
|--------------------------------------------------------------|------------------------------------------|----------|-----------|----------|----------------------------------------------------------------------------------|
| `trnSupCode`                                                 | char(100)                                | yes*     | yes       |          | -                                                                                |
| `trnSupName`                                                 | char(100)                                |          | yes       |          | -                                                                                |
| `trnSupTelephone`                                            | phone(100)                               |          | yes       |          | -                                                                                |
| `trnSupLogo`                                                 | image                                    |          | yes       |          | -                                                                                |
| `trnSupWebsite`                                              | url(100)                                 |          | yes       |          | -                                                                                |

