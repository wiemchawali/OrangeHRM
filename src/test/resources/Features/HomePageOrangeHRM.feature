Feature: verif menu homepage

Scenario Outline: acceder  a cxhaque menu de homepage

Given utilisateur est connecté avec valide credentials

When utilisateur clique sur le "<menu>"

Then la page de menu est affiché "<menu>"

Examples:

|menu    |
|Admin   |
|PIM     |
|Leave   |
|Time    |
|Recruitment|
|My Info |
|Performance|
|Dashboard|
|Directory|
|Maintenance|
|Claim   |
|Buzz    | 


