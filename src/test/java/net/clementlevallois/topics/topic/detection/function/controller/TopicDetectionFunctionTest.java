package net.clementlevallois.topics.topic.detection.function.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.clementlevallois.cowo.controller.CowoStage;
import java.util.Set;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TopicDetectionFunctionTest {

    @Test
    void returnsTermsGraphAndLineIdsForTheCurrentCorpus() {
        TopicDetectionFunction function = new TopicDetectionFunction();
        List<CowoStage> stages = new ArrayList<>();
        function.setProgressListener(stages::add);
        TreeMap<Integer, String> lines = new TreeMap<>(Map.of(
                10, "telescope galaxy orbit", 20, "galaxy orbit", 30, "telescope galaxy"));
        function.analyze(lines, "en", Set.of(), false, false, 70, 1, 3, 1, false);
        assertEquals(CowoStage.EXPORTING, stages.getLast());
        assertEquals(lines.keySet(), function.getLinesAndTheirKeyTopics().keySet());
        assertTrue(function.getTopicsNumberToKeyTerms().values().stream()
                .anyMatch(terms -> terms.getElementSet().contains("galaxy")));
        assertTrue(function.getGexfOfSemanticNetwork().contains("label=\"galaxy\""));

        TreeMap<Integer, String> next = new TreeMap<>(Map.of(42, "copper silver metal"));
        function.analyze(next, "en", Set.of(), false, false, 70, 1, 3, 1, false);
        assertEquals(Set.of(42), function.getLinesAndTheirKeyTopics().keySet());
    }
}
