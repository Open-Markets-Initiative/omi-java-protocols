package omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.branches;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.structs.GoodTillDateSeconds;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.structs.GoodTillDays;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.ByteOps;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.GroupEntry;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.PrintOptions;

/**
 * The GoodTillDate branch: one of 2 records of 4 bytes, chosen by the text each holds where its rule compares.
 *
 * <p>Number of days for a GTD order, or an absolute date in seconds from midnight January 1 1980. Non-zero only when the GTC flag is off</p>
 *
 * <p>A case's own rules, such as one scaling its digits, are not applied: each case holds its fields as they arrive.</p>
 */
public final class GoodTillDate implements GroupEntry {

    /**
     * This branch's fixed width on the wire, whichever case it holds.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * This branch's declared name.
     */
    public static final String NAME = "GoodTillDate";

    /**
     * The cases of this branch, in the order their rules are tried.
     */
    public enum Case {
        /**
         * Selected when GoodTillDateSeconds is greater than 32767.
         */
        GOOD_TILL_DATE_SECONDS,
        /**
         * Selected when no other case is.
         */
        GOOD_TILL_DAYS
    }

    private final GoodTillDateSeconds goodTillDateSeconds = new GoodTillDateSeconds();
    private final GoodTillDays goodTillDays = new GoodTillDays();
    private Case selected = Case.GOOD_TILL_DAYS;

    /**
     * Returns the case this branch holds: the one its rules selected, or the one last chosen.
     *
     * @return the selected case
     */
    public Case selected() {
        return selected;
    }

    /**
     * Chooses the case to encode, writing what its rule compares into that case's fields, so its bytes select it again.
     *
     * <p>The default case has no rule of its own, so its fields are left as they are.</p>
     *
     * <p>A case selected by the value of an integer it holds keeps that value, so encode refuses a case whose value selects another.</p>
     *
     * @param value the case
     */
    public void select(Case value) {
        Objects.requireNonNull(value, "value");
        switch (value) {
            case GOOD_TILL_DATE_SECONDS -> {
            }
            case GOOD_TILL_DAYS -> {
            }
        }
        selected = value;
    }

    /**
     * Returns the GoodTillDateSeconds case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public GoodTillDateSeconds goodTillDateSeconds() {
        return goodTillDateSeconds;
    }

    /**
     * Returns the GoodTillDays case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public GoodTillDays goodTillDays() {
        return goodTillDays;
    }

    /**
     * Returns the record of the selected case.
     *
     * @return the selected case's record
     */
    public GroupEntry entry() {
        return switch (selected) {
            case GOOD_TILL_DATE_SECONDS -> goodTillDateSeconds;
            case GOOD_TILL_DAYS -> goodTillDays;
        };
    }

    private static Case caseFor(byte[] data, int offset) {
        if (ByteOps.signed(data, offset + 0, 4, false) > 32767L) {
            return Case.GOOD_TILL_DATE_SECONDS;
        }
        return Case.GOOD_TILL_DAYS;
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
        clear();
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return entry().parseFrom(data, offset, end);
        }
        Case chosen = caseFor(data, offset);
        if (chosen == null) {
            return false;
        }
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        byte[] bytes = toBytes();
        System.arraycopy(bytes, 0, data, offset, bytes.length);
        return offset + bytes.length;
    }

    @Override
    public byte[] toBytes() {
        byte[] bytes = entry().toBytes();
        if (caseFor(bytes, 0) != selected) {
            throw new IllegalStateException("the " + selected + " case holds a value its rule does not select");
        }
        return bytes;
    }

    @Override
    public void clear() {
        goodTillDateSeconds.clear();
        goodTillDays.clear();
        selected = Case.GOOD_TILL_DAYS;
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
        return other instanceof GoodTillDate branch && branch.selected == selected ? entry().diffFields(branch.entry()) : fields();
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
        return this == other || other instanceof GoodTillDate branch && branch.selected == selected && branch.entry().equals(entry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(selected, entry());
    }
}
