package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.branches;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums.SymbolType;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.SymbolTypeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.structs.SymbolNum;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.structs.SymbolText;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.GroupEntry;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.PrintOptions;

/**
 * The SymSymbolX branch: one of 2 records, each as wide as its own fields, chosen by the SymbolType its holder reads before it.
 *
 * <p>Branch</p>
 *
 * <p>A case's own rules, such as one scaling its digits, are not applied: each case holds its fields as they arrive.</p>
 */
public final class SymSymbolX implements GroupEntry {

    /**
     * The width of this branch's narrowest case: the least it occupies on the wire.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * This branch's declared name.
     */
    public static final String NAME = "SymSymbolX";

    /**
     * The cases of this branch, in the order their rules are tried.
     */
    public enum Case {
        /**
         * Selected when its holder's SymbolType is 1.
         */
        SYMBOL_NUM,
        /**
         * Selected when its holder's SymbolType is 2.
         */
        SYMBOL_TEXT
    }

    private final SymbolNum symbolNum = new SymbolNum();
    private final SymbolText symbolText = new SymbolText();
    private Case selected = Case.SYMBOL_NUM;

    /**
     * Returns the case this branch holds: the one its rules selected, or the one last chosen.
     *
     * @return the selected case
     */
    public Case selected() {
        return selected;
    }

    /**
     * Chooses the case to encode. Its holder writes the SymbolType that selects it, so its bytes select it again.
     *
     * @param value the case
     */
    public void select(Case value) {
        selected = Objects.requireNonNull(value, "value");
    }

    /**
     * Returns the case a SymbolType selects, rules tried in order.
     *
     * @param symbolType the field its holder read before this branch
     * @return the selected case, or null when it selects none
     */
    public static Case caseFor(SymbolTypeField symbolType) {
        if (symbolType.value() == SymbolType.NUMERIC_PRODUCT_ID) {
            return Case.SYMBOL_NUM;
        }
        if (symbolType.value() == SymbolType.TEXT_PRODUCT_ID) {
            return Case.SYMBOL_TEXT;
        }
        return null;
    }

    /**
     * Writes the SymbolType that selects the case this branch holds.
     *
     * @param symbolType the field its holder writes before this branch
     */
    public void writeKey(SymbolTypeField symbolType) {
        switch (selected) {
            case SYMBOL_NUM -> symbolType.value(SymbolType.NUMERIC_PRODUCT_ID);
            case SYMBOL_TEXT -> symbolType.value(SymbolType.TEXT_PRODUCT_ID);
        }
    }

    /**
     * Decodes the case a SymbolType selects.
     *
     * @param symbolType the field its holder read before this branch
     * @param data   the buffer to decode from
     * @param offset the index of this branch's first byte
     * @param end    the index just past the last byte this branch may read
     * @return true when the key selects a case and its record decoded
     */
    public boolean parseFrom(SymbolTypeField symbolType, byte[] data, int offset, int end) {
        clear();
        Case chosen = caseFor(symbolType);
        if (chosen == null) {
            return false;
        }
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    /**
     * Returns the SymbolNum case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public SymbolNum symbolNum() {
        return symbolNum;
    }

    /**
     * Returns the SymbolText case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public SymbolText symbolText() {
        return symbolText;
    }

    /**
     * Returns the record of the selected case.
     *
     * @return the selected case's record
     */
    public GroupEntry entry() {
        return switch (selected) {
            case SYMBOL_NUM -> symbolNum;
            case SYMBOL_TEXT -> symbolText;
        };
    }

    /**
     * Returns the selected case's declared padding runs, as consecutive offset and length pairs relative to the start of this branch.
     *
     * @return the padding runs, empty when the selected case has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the selected case's declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this branch's first byte, relative to the start of the message
     * @return the offset just past this branch's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        switch (selected) {
            case SYMBOL_NUM -> declared(runs, offset, SymbolNum.padding());
            case SYMBOL_TEXT -> { }
        }
        return offset + byteLength();
    }

    private static void declared(IntStream.Builder runs, int offset, int[] padding) {
        for (int run = 0; run < padding.length; run += 2) {
            runs.add(offset + padding[run]).add(padding[run + 1]);
        }
    }

    @Override
    public int byteLength() {
        return entry().byteLength();
    }

    @Override
    public Optional<byte[]> raw() {
        return entry().raw();
    }

    @Override
    public boolean isDecoded() {
        return entry().isDecoded();
    }

    @Override
    public boolean isRecognized() {
        return entry().isRecognized();
    }

    @Override
    public boolean isValid() {
        return entry().isValid();
    }

    @Override
    public Optional<Field> failedAt() {
        return entry().failedAt();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        Case chosen = selected;
        clear();
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        return entry().encode(data, offset);
    }

    @Override
    public byte[] toBytes() {
        return entry().toBytes();
    }

    @Override
    public void clear() {
        symbolNum.clear();
        symbolText.clear();
        selected = Case.SYMBOL_NUM;
    }

    @Override
    public List<Field> fields() {
        return entry().fields();
    }

    @Override
    public Optional<Field> field(String name) {
        return entry().field(name);
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        return other instanceof SymSymbolX branch && branch.selected == selected ? entry().diffFields(branch.entry()) : fields();
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }
        entry().toFormattedString(builder, options);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        return this == other || other instanceof SymSymbolX branch && branch.selected == selected && branch.entry().equals(entry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(selected, entry());
    }
}
