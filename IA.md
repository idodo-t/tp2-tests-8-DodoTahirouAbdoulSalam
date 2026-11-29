# Utilisation de l'IA - TP2 LangChain4j

Nom : DODO TAHIROU ABDOUL SALAM - EMSI 5IASD G6 - n° 8
Dépôt : https://github.com/idodo-t/tp2-tests-8-DodoTahirouAbdoulSalam

## Utilisation 1 : classe MeteoTool qui ne compile pas

### Problème rencontré
Après avoir copié la classe MeteoTool du prof dans IntelliJ, la compilation Maven échouait avec deux erreurs : « reached end of file while parsing » (ligne 71) et « 'try' without 'catch', 'finally' or resource declarations » (ligne 33).

### Raison de l'utilisation de l'IA
Je ne voyais pas d'où venait l'erreur : le code semblait identique à celui de la page du prof et je ne comprenais pas le message « reached end of file ».

### Prompt utilisé
« la j ai ce probleme : » (avec une capture d'écran d'IntelliJ montrant les deux erreurs)

### Réponse de l'IA
« Le fichier MeteoTool.java s'arrête à la ligne 71, après `);`. La fin du code n'a pas été collée : le `try` n'a pas de `catch`, d'où "reached end of file while parsing". » L'IA m'a ensuite redonné le fichier complet, avec la fin de la méthode et les deux blocs `catch`.

### Ce que j'ai appris
J'ai compris que « reached end of file while parsing » veut dire que le compilateur arrive à la fin du fichier alors qu'il attend encore du code, ici parce qu'il manquait la fin de la méthode. Les deux erreurs avaient la même cause : mon copier-coller était incomplet. En Java, un bloc `try` doit toujours être suivi d'un `catch` ou d'un `finally`, sinon le code ne compile pas. Maintenant, après un copier-coller, je vérifie que les accolades se ferment bien et que la fin du fichier est présente.

## Utilisation 2 : configurer le logging pour voir les échanges avec le LLM

### Problème rencontré
Je devais afficher les requêtes et réponses échangées avec le LLM pour le Test 7. Mon premier essai n'affichait aucun JSON, seulement l'avertissement de LangChain4j sur les gestionnaires d'erreurs d'outils.

### Raison de l'utilisation de l'IA
Je n'étais pas sûr de savoir comment activer les logs et je ne comprenais pas pourquoi rien ne s'affichait.

### Prompt utilisé
« ?? » (avec la sortie console sans logs), puis « je pose quelle question : » après avoir relancé le programme avec la bonne configuration.

### Réponse de l'IA
L'IA m'a indiqué d'ajouter `.logRequests(true)` et `.logResponses(true)` au builder de `GoogleGenAiChatModel`, de vérifier le fichier `src/main/resources/logback.xml` avec le niveau DEBUG pour `dev.langchain4j`, et de vérifier que je relançais bien `Test7Outils` (et non `TestMeteo`, comme je l'avais fait par erreur auparavant).

### Ce que j'ai appris
J'ai compris qu'il faut deux choses pour voir les logs : activer `logRequests` et `logResponses` sur le modèle, et configurer la bibliothèque de logging (logback, via SLF4J) avec un fichier `logback.xml`. Sans cette configuration, rien ne s'affiche. J'ai aussi compris que le niveau de log compte : en INFO, on voit moins de détails qu'en DEBUG. Enfin, j'ai appris à vérifier quelle classe je lance : j'avais exécuté `TestMeteo` au lieu de `Test7Outils`, et cela m'a fait perdre du temps.

## Utilisation 3 : comprendre le fonctionnement des outils à partir des logs

### Problème rencontré
Je devais expliquer, pour chaque partie des échanges avec le LLM, qui l'envoie, si c'est une requête ou une réponse, et à quoi elle sert, avec les 2 outils (géolocalisation et météo).

### Raison de l'utilisation de l'IA
Les logs sont très longs et répètent l'historique à chaque requête ; je ne savais pas distinguer ce qui était nouveau de ce qui était répété.

### Prompt utilisé
Le texte complet des logs de la console après la question sur Tokyo, collé dans la conversation.

### Réponse de l'IA
L'IA a identifié 6 parties : la requête initiale avec la description des 2 outils, la demande d'exécution de `getCoordonnees` par le LLM, le résultat de l'outil renvoyé par l'application, la demande d'exécution de `isPluiePrevue`, le résultat `false`, puis la réponse finale du LLM. Elle a aussi calculé les tokens : 358 + 410 + 473 en entrée, 18 + 47 + 46 en sortie, soit 1352 au total.

### Ce que j'ai appris
J'ai compris que le LLM n'exécute jamais les outils lui-même : il envoie seulement une demande (`toolExecutionRequests`) avec le nom de l'outil et les arguments, et c'est mon application qui exécute la méthode Java, puis renvoie le résultat. Pour une seule question avec 2 outils, il y a 3 requêtes au LLM. L'API n'a pas d'état, donc chaque requête renvoie tout l'historique et la description des outils, ce qui fait grimper les tokens (1352 pour une seule question). J'ai aussi compris que `finishReason = TOOL_EXECUTION` signifie que le LLM attend un résultat d'outil, et `STOP` qu'il a terminé. Pour réduire le coût, on peut regrouper la géolocalisation et la météo dans un seul outil.

## Utilisation 4 : remettre le projet dans son état d'origine après un test

### Problème rencontré
Après le test du RAG avec « Marseille », je devais remettre « Paris » dans `infos.txt` et la question du chat dans le code, puis commiter.

### Raison de l'utilisation de l'IA
Je voulais éviter les erreurs de modification à la main avec les accents et les guillemets dans IntelliJ.

### Prompt utilisé
« donne moi une cmd pour les faire directement : Remettez d'abord Paris dans infos.txt et la question du chat dans le code, puis : »

### Réponse de l'IA
Un bloc PowerShell qui remplace « Marseille » par « Paris » dans `infos.txt`, remplace la question dans `Test5Rag1.java`, affiche le résultat pour vérification, puis lance `git add`, `git commit` et `git push`.

### Ce que j'ai appris
J'ai compris qu'on peut modifier le contenu d'un fichier depuis PowerShell en le lisant, en remplaçant un texte, puis en le réécrivant. J'ai aussi appris à vérifier le résultat (avec `Get-Content` et `Select-String`) avant de commiter. Quand Git a affiché « nothing to commit, working tree clean » et « Everything up-to-date », j'ai compris que mes modifications avaient déjà été commitées et envoyées auparavant, et qu'il n'y avait donc rien à refaire.