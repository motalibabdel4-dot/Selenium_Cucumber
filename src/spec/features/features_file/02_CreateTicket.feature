@createTicket @smoketest  @sanitytest
Feature: Creation Ticket
  ETQ utilisateur je souhaite creer un ticket
  
  Background:
    Given Je me connecte sur le site proservices
    When Je saisis l'adresse mail
    And Je saisis le mot de passe
    And Je clique sur le bouton se connecter


  Scenario: Je souhaite creer un tickets
    Then Je clique sur le bouton Creation Ticket