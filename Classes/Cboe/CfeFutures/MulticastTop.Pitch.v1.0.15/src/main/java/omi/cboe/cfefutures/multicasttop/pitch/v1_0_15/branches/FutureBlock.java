package omi.cboe.cfefutures.multicasttop.pitch.v1_0_15.branches;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import omi.cboe.cfefutures.multicasttop.pitch.v1_0_15.fields.VarianceBlockOffsetField;
import omi.cboe.cfefutures.multicasttop.pitch.v1_0_15.structs.StandardFuture;
import omi.cboe.cfefutures.multicasttop.pitch.v1_0_15.structs.VarianceFuture;
import omi.cboe.cfefutures.multicasttop.pitch.v1_0_15.types.Field;
import omi.cboe.cfefutures.multicasttop.pitch.v1_0_15.types.GroupEntry;
import omi.cboe.cfefutures.multicasttop.pitch.v1_0_15.types.PrintOptions;

/**
 * The FutureBlock branch: one of 2 records, each as wide as its own fields, chosen by the VarianceBlockOffset its holder reads before it.
 *
 * <p>Branch</p>
 *
 * <p>A case's own rules, such as one scaling its digits, are not applied: each case holds its fields as they arrive.</p>
 */
public final class FutureBlock implements GroupEntry {

    /**
     * The width of this branch's narrowest case: the least it occupies on the wire.
     */
    public static final int MINIMUM_BYTE_LENGTH = 0;

    /**
     * This branch's declared name.
     */
    public static final String NAME = "FutureBlock";

    /**
     * The cases of this branch, in the order their rules are tried.
     */
    public enum Case {
        /**
         * Selected when its holder's VarianceBlockOffset is 0.
         */
        STANDARD_FUTURE,
        /**
         * Selected when its holder's VarianceBlockOffset is 41.
         */
        VARIANCE_FUTURE
    }

    private final StandardFuture standardFuture = new StandardFuture();
    private final VarianceFuture varianceFuture = new VarianceFuture();
    private Case selected = Case.STANDARD_FUTURE;

    /**
     * Returns the case this branch holds: the one its rules selected, or the one last chosen.
     *
     * @return the selected case
     */
    public Case selected() {
        return selected;
    }

    /**
     * Chooses the case to encode. Its holder writes the VarianceBlockOffset that selects it, so its bytes select it again.
     *
     * @param value the case
     */
    public void select(Case value) {
        selected = Objects.requireNonNull(value, "value");
    }

    /**
     * Returns the case a VarianceBlockOffset selects, rules tried in order.
     *
     * @param varianceBlockOffset the field its holder read before this branch
     * @return the selected case, or null when it selects none
     */
    public static Case caseFor(VarianceBlockOffsetField varianceBlockOffset) {
        if (varianceBlockOffset.value() == 0L) {
            return Case.STANDARD_FUTURE;
        }
        if (varianceBlockOffset.value() == 41L) {
            return Case.VARIANCE_FUTURE;
        }
        return null;
    }

    /**
     * Writes the VarianceBlockOffset that selects the case this branch holds.
     *
     * @param varianceBlockOffset the field its holder writes before this branch
     */
    public void writeKey(VarianceBlockOffsetField varianceBlockOffset) {
        switch (selected) {
            case STANDARD_FUTURE -> varianceBlockOffset.value((short) 0);
            case VARIANCE_FUTURE -> varianceBlockOffset.value((short) 41);
        }
    }

    /**
     * Decodes the case a VarianceBlockOffset selects.
     *
     * @param varianceBlockOffset the field its holder read before this branch
     * @param legCountInput the LegCount its holder read, which its cases read
     * @param data   the buffer to decode from
     * @param offset the index of this branch's first byte
     * @param end    the index just past the last byte this branch may read
     * @return true when the key selects a case and its record decoded
     */
    public boolean parseFrom(VarianceBlockOffsetField varianceBlockOffset, long legCountInput, byte[] data, int offset, int end) {
        clear();
        standardFuture.legCountInput(legCountInput);
        varianceFuture.legCountInput(legCountInput);
        Case chosen = caseFor(varianceBlockOffset);
        if (chosen == null) {
            return false;
        }
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    /**
     * Returns the LegCount its holder writes for the case this branch holds: the size of the list it counts.
     *
     * @return the value, or empty when the case held reads none
     */
    public OptionalLong legCountInputWritten() {
        return switch (selected) {
            case STANDARD_FUTURE -> OptionalLong.of(standardFuture.futureLeg().size());
            case VARIANCE_FUTURE -> OptionalLong.of(varianceFuture.futureLeg().size());
        };
    }

    /**
     * Returns the StandardFuture case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public StandardFuture standardFuture() {
        return standardFuture;
    }

    /**
     * Returns the VarianceFuture case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public VarianceFuture varianceFuture() {
        return varianceFuture;
    }

    /**
     * Returns the record of the selected case.
     *
     * @return the selected case's record
     */
    public GroupEntry entry() {
        return switch (selected) {
            case STANDARD_FUTURE -> standardFuture;
            case VARIANCE_FUTURE -> varianceFuture;
        };
    }

    /**
     * Returns the declared padding runs: none, as no case of a branch holds padding.
     *
     * @return an empty array
     */
    public static int[] padding() {
        return new int[0];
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
        standardFuture.clear();
        varianceFuture.clear();
        selected = Case.STANDARD_FUTURE;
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
        return other instanceof FutureBlock branch && branch.selected == selected ? entry().diffFields(branch.entry()) : fields();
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
        return this == other || other instanceof FutureBlock branch && branch.selected == selected && branch.entry().equals(entry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(selected, entry());
    }
}
