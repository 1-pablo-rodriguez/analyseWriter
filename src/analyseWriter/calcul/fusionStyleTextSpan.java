package analyseWriter.calcul;

import java.util.List;
import java.util.Objects;

import cXML.node;

public class fusionStyleTextSpan {


    /**
     * Fusionne nod avec son frère suivant (text:span) si leurs styles de texte sont identiques.
     * @return true si fusion effectuée, sinon false.
     */
    public static boolean isStyleIsEqualsToTheNextTextSpan(node nod) {

        if (nod == null) return false;
        if (!"text:span".equals(nod.getNomElt())) return false;

        node nodeNext = nod.retourneLeNodeFrereApres();
        if (nodeNext == null) return false;
        if (!"text:span".equals(nodeNext.getNomElt())) return false;

        String style1 = safeAttr(nod, "text:style-name");
        String style2 = safeAttr(nodeNext, "text:style-name");

        // Cas: pas de style-name => on peut décider:
        // - soit refuser la fusion
        // - soit considérer qu'ils ont le même "style implicite"
        // Ici: on fusionne uniquement si les deux sont identiques (y compris null)
        if (!Objects.equals(style1, style2)) {
            // ATTENTION: ils peuvent être différents mais avoir les mêmes text-properties via héritage.
            // Si tu veux gérer l'héritage, c'est un autre chantier. Ici on reste simple/strict.
            return false;
        }


        mergeSpanAndRemoveNext(nod, nodeNext);
        
        
        return true;

    }

    // ---------------------- Helpers ----------------------

    private static String safeAttr(node n, String key) {
        if (n == null) return null;
        if (n.getAttributs() == null) return null;
        return n.getAttributs().get(key);
    }


    /**
     * Fusionne le contenu du second span dans le premier, puis supprime le second du parent.
     * Conserve les segments de contenu (ta structure ArrayList<String>).
     */
    private static void mergeSpanAndRemoveNext(node current, node next) {
        if (current == null || next == null) return;

        List<String> cur = current.getContenu();
        List<String> nxt = next.getContenu();

        if (nxt != null && !nxt.isEmpty()) {
            if (cur == null) {
                // Si getContenu() peut être null, tu dois avoir un setter ; sinon adapte.
                // Ici, on suppose cur jamais null. Si c’est faux, dis-moi ta classe node.
            } else if (cur.isEmpty()) {
                // Si current n'a pas de segment, on ajoute tout
                cur.addAll(nxt);
            } else {
                // Concat le premier segment de next dans le dernier de current
                int lastIndex = cur.size() - 1;
//                cur.set(cur.size() - 1, (last == null ? "" : last) + (nxt.get(0) == null ? "" : nxt.get(0)));

                // Puis on ajoute le reste des segments
                int j = 0;
                for (int i = lastIndex; i < lastIndex + nxt.size() ; i++) {
                    cur.add(nxt.get(j));
                    j++;
                 }
            }
        }
        
        current.getNodes().addAll(next.getNodes());

        if (current.getParent() != null) {
            current.getParent().supprimeFirstNodeEnfant(next);
        }
    }
}


