byte_min, byte_max = -128, 127
short_min, short_max = -32768, 32767

print("BYTE  :", byte_min, "à", byte_max)
print("SHORT :", short_min, "à", short_max)

valMaxTypeByte = 127
resultat_overflow = ((valMaxTypeByte + 3 + 128) % 256) - 128  
print("Somme type byte (simulée avec overflow):", resultat_overflow)

somme_correcte = valMaxTypeByte + 3
print("Somme correcte:", somme_correcte)