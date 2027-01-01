package omi.miax.sapphireoptions.expressorders.meo.v1_1_d.branches;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.enums.LiquidityUnitType;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.fields.LiquidityUnitTypeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.structs.AutoReplaceOrder;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.structs.LiquidityUnitBytes;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.structs.StandardBinaryOrderCancel;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.structs.StandardBinaryOrderCancelReplace;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.structs.StandardBinaryOrderNew;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.types.Field;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.types.GroupEntry;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_d.types.PrintOptions;

/**
 * The LiquidityUnit branch: one of 5 records of 39 bytes, chosen by the LiquidityUnitType its holder reads before it.
 *
 * <p>Branch</p>
 *
 * <p>A case's own rules, such as one scaling its digits, are not applied: each case holds its fields as they arrive.</p>
 */
public final class LiquidityUnit implements GroupEntry {

    /**
     * This branch's fixed width on the wire, whichever case it holds.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * This branch's declared name.
     */
    public static final String NAME = "LiquidityUnit";

    /**
     * The cases of this branch, in the order their rules are tried.
     */
    public enum Case {
        /**
         * Selected when its holder's LiquidityUnitType is A.
         */
        AUTO_REPLACE_ORDER,
        /**
         * Selected when its holder's LiquidityUnitType is O.
         */
        STANDARD_BINARY_ORDER_NEW,
        /**
         * Selected when its holder's LiquidityUnitType is R.
         */
        STANDARD_BINARY_ORDER_CANCEL_REPLACE,
        /**
         * Selected when its holder's LiquidityUnitType is C.
         */
        STANDARD_BINARY_ORDER_CANCEL,
        /**
         * Selected when no other case is.
         */
        LIQUIDITY_UNIT_BYTES
    }

    private final AutoReplaceOrder autoReplaceOrder = new AutoReplaceOrder();
    private final StandardBinaryOrderNew standardBinaryOrderNew = new StandardBinaryOrderNew();
    private final StandardBinaryOrderCancelReplace standardBinaryOrderCancelReplace = new StandardBinaryOrderCancelReplace();
    private final StandardBinaryOrderCancel standardBinaryOrderCancel = new StandardBinaryOrderCancel();
    private final LiquidityUnitBytes liquidityUnitBytes = new LiquidityUnitBytes();
    private Case selected = Case.LIQUIDITY_UNIT_BYTES;

    /**
     * Returns the case this branch holds: the one its rules selected, or the one last chosen.
     *
     * @return the selected case
     */
    public Case selected() {
        return selected;
    }

    /**
     * Chooses the case to encode. Its holder writes the LiquidityUnitType that selects it, so its bytes select it again.
     *
     * <p>The default case has no value of its own, so the holder's is left as it is.</p>
     *
     * @param value the case
     */
    public void select(Case value) {
        selected = Objects.requireNonNull(value, "value");
    }

    /**
     * Returns the case a LiquidityUnitType selects, rules tried in order.
     *
     * @param liquidityUnitType the field its holder read before this branch
     * @return the selected case, or null when it selects none
     */
    public static Case caseFor(LiquidityUnitTypeField liquidityUnitType) {
        if (liquidityUnitType.value() == LiquidityUnitType.AUTO_REPLACE_ORDER) {
            return Case.AUTO_REPLACE_ORDER;
        }
        if (liquidityUnitType.value() == LiquidityUnitType.STANDARD_BINARY_ORDER_NEW) {
            return Case.STANDARD_BINARY_ORDER_NEW;
        }
        if (liquidityUnitType.value() == LiquidityUnitType.STANDARD_BINARY_ORDER_CANCEL_REPLACE) {
            return Case.STANDARD_BINARY_ORDER_CANCEL_REPLACE;
        }
        if (liquidityUnitType.value() == LiquidityUnitType.STANDARD_BINARY_ORDER_CANCEL) {
            return Case.STANDARD_BINARY_ORDER_CANCEL;
        }
        return Case.LIQUIDITY_UNIT_BYTES;
    }

    /**
     * Writes the LiquidityUnitType that selects the case this branch holds.
     *
     * @param liquidityUnitType the field its holder writes before this branch
     */
    public void writeKey(LiquidityUnitTypeField liquidityUnitType) {
        switch (selected) {
            case AUTO_REPLACE_ORDER -> liquidityUnitType.value(LiquidityUnitType.AUTO_REPLACE_ORDER);
            case STANDARD_BINARY_ORDER_NEW -> liquidityUnitType.value(LiquidityUnitType.STANDARD_BINARY_ORDER_NEW);
            case STANDARD_BINARY_ORDER_CANCEL_REPLACE -> liquidityUnitType.value(LiquidityUnitType.STANDARD_BINARY_ORDER_CANCEL_REPLACE);
            case STANDARD_BINARY_ORDER_CANCEL -> liquidityUnitType.value(LiquidityUnitType.STANDARD_BINARY_ORDER_CANCEL);
            case LIQUIDITY_UNIT_BYTES -> { }
        }
    }

    /**
     * Decodes the case a LiquidityUnitType selects.
     *
     * @param liquidityUnitType the field its holder read before this branch
     * @param data   the buffer to decode from
     * @param offset the index of this branch's first byte
     * @param end    the index just past the last byte this branch may read
     * @return true when the key selects a case and its record decoded
     */
    public boolean parseFrom(LiquidityUnitTypeField liquidityUnitType, byte[] data, int offset, int end) {
        clear();
        Case chosen = caseFor(liquidityUnitType);
        if (chosen == null) {
            return false;
        }
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    /**
     * Returns the AutoReplaceOrder case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public AutoReplaceOrder autoReplaceOrder() {
        return autoReplaceOrder;
    }

    /**
     * Returns the StandardBinaryOrderNew case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public StandardBinaryOrderNew standardBinaryOrderNew() {
        return standardBinaryOrderNew;
    }

    /**
     * Returns the StandardBinaryOrderCancelReplace case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public StandardBinaryOrderCancelReplace standardBinaryOrderCancelReplace() {
        return standardBinaryOrderCancelReplace;
    }

    /**
     * Returns the StandardBinaryOrderCancel case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public StandardBinaryOrderCancel standardBinaryOrderCancel() {
        return standardBinaryOrderCancel;
    }

    /**
     * Returns the LiquidityUnitBytes case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public LiquidityUnitBytes liquidityUnitBytes() {
        return liquidityUnitBytes;
    }

    /**
     * Returns the record of the selected case.
     *
     * @return the selected case's record
     */
    public GroupEntry entry() {
        return switch (selected) {
            case AUTO_REPLACE_ORDER -> autoReplaceOrder;
            case STANDARD_BINARY_ORDER_NEW -> standardBinaryOrderNew;
            case STANDARD_BINARY_ORDER_CANCEL_REPLACE -> standardBinaryOrderCancelReplace;
            case STANDARD_BINARY_ORDER_CANCEL -> standardBinaryOrderCancel;
            case LIQUIDITY_UNIT_BYTES -> liquidityUnitBytes;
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
            case AUTO_REPLACE_ORDER -> declared(runs, offset, AutoReplaceOrder.padding());
            case STANDARD_BINARY_ORDER_NEW -> declared(runs, offset, StandardBinaryOrderNew.padding());
            case STANDARD_BINARY_ORDER_CANCEL_REPLACE -> declared(runs, offset, StandardBinaryOrderCancelReplace.padding());
            case STANDARD_BINARY_ORDER_CANCEL -> declared(runs, offset, StandardBinaryOrderCancel.padding());
            case LIQUIDITY_UNIT_BYTES -> { }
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
        return BYTE_LENGTH;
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
        autoReplaceOrder.clear();
        standardBinaryOrderNew.clear();
        standardBinaryOrderCancelReplace.clear();
        standardBinaryOrderCancel.clear();
        liquidityUnitBytes.clear();
        selected = Case.LIQUIDITY_UNIT_BYTES;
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
        return other instanceof LiquidityUnit branch && branch.selected == selected ? entry().diffFields(branch.entry()) : fields();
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
        return this == other || other instanceof LiquidityUnit branch && branch.selected == selected && branch.entry().equals(entry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(selected, entry());
    }
}
