# ☕ CaféExpress — Application Mobile Android
 
> Application de commande de café développée avec Android Studio en Java.
### LoginActivity 
Saisir prenom 
 ### 🏠 MainActivity
- Affichage du menu avec **HorizontalScrollView** (cartes scrollables)
- **Spinner** pour filtrer par catégorie (All / Hot Drinks / Cold Drinks / Food)
- **AlertDialog** au clic sur chaque carte — description + prix
- Filtre dynamique des cartes avec `setVisibility()`
- Navigation vers `OrderActivity` via **Intent explicite** + `putExtra`
### 🛒 OrderActivity (Activity2)
- Quantité **+ / −** individuelle pour chaque boisson et food
- **RadioGroup** pour le niveau de sucre (Sans sucre / Normal / Extra)
- Calcul automatique du **total** avec tableaux `quantities[]` et `prices[]`
- Navigation vers `FacteurActivity` via **Intent explicite** + `putExtra`
- **Intent implicite** `ACTION_VIEW` → partage localisation Google Maps
### 📋 FacteurActivity
- Affichage du **reçu détaillé** avec nom client, items, sucre, total
- **RadioGroup** méthode de paiement (Espèces / Carte / En ligne)
- Bouton **Payer** avec confirmation Toast
- **Intent implicite** `ACTION_SEND` → partage facture (WhatsApp / Gmail / SMS)
- Bouton retour avec `finish()`
---
