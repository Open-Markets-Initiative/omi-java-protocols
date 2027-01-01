package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.branches;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.fields.MessageTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.structs.ReportHeaderBody;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.structs.ReportStatisticsBody;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.structs.ReportTrailerBody;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.GroupEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.PrintOptions;

/**
 * The ReportBody branch: one of 3 records, each as wide as its own fields, chosen by the MessageType its holder reads before it.
 *
 * <p>Branch</p>
 *
 * <p>A case's own rules, such as one scaling its digits, are not applied: each case holds its fields as they arrive.</p>
 */
public final class ReportBody implements GroupEntry {

    /**
     * The width of this branch's narrowest case: the least it occupies on the wire.
     */
    public static final int MINIMUM_BYTE_LENGTH = 5;

    /**
     * This branch's declared name.
     */
    public static final String NAME = "ReportBody";

    /**
     * The cases of this branch, in the order their rules are tried.
     */
    public enum Case {
        /**
         * Selected when its holder's MessageType is H, or when its holder's MessageType is X, or when its holder's MessageType is L.
         */
        REPORT_HEADER_BODY,
        /**
         * Selected when its holder's MessageType is R, or when its holder's MessageType is Y, or when its holder's MessageType is M.
         */
        REPORT_STATISTICS_BODY,
        /**
         * Selected when its holder's MessageType is T, or when its holder's MessageType is Z, or when its holder's MessageType is N.
         */
        REPORT_TRAILER_BODY
    }

    private final ReportHeaderBody reportHeaderBody = new ReportHeaderBody();
    private final ReportStatisticsBody reportStatisticsBody = new ReportStatisticsBody();
    private final ReportTrailerBody reportTrailerBody = new ReportTrailerBody();
    private Case selected = Case.REPORT_HEADER_BODY;

    /**
     * Returns the case this branch holds: the one its rules selected, or the one last chosen.
     *
     * @return the selected case
     */
    public Case selected() {
        return selected;
    }

    /**
     * Chooses the case to encode. Its holder writes the MessageType that selects it, so its bytes select it again.
     *
     * @param value the case
     */
    public void select(Case value) {
        selected = Objects.requireNonNull(value, "value");
    }

    /**
     * Returns the case a MessageType selects, rules tried in order.
     *
     * @param messageType the field its holder read before this branch
     * @return the selected case, or null when it selects none
     */
    public static Case caseFor(MessageTypeField messageType) {
        if (messageType.value() == 'H') {
            return Case.REPORT_HEADER_BODY;
        }
        if (messageType.value() == 'X') {
            return Case.REPORT_HEADER_BODY;
        }
        if (messageType.value() == 'L') {
            return Case.REPORT_HEADER_BODY;
        }
        if (messageType.value() == 'R') {
            return Case.REPORT_STATISTICS_BODY;
        }
        if (messageType.value() == 'Y') {
            return Case.REPORT_STATISTICS_BODY;
        }
        if (messageType.value() == 'M') {
            return Case.REPORT_STATISTICS_BODY;
        }
        if (messageType.value() == 'T') {
            return Case.REPORT_TRAILER_BODY;
        }
        if (messageType.value() == 'Z') {
            return Case.REPORT_TRAILER_BODY;
        }
        if (messageType.value() == 'N') {
            return Case.REPORT_TRAILER_BODY;
        }
        return null;
    }

    /**
     * Writes the MessageType that selects the case this branch holds.
     *
     * @param messageType the field its holder writes before this branch
     */
    public void writeKey(MessageTypeField messageType) {
        switch (selected) {
            case REPORT_HEADER_BODY -> messageType.value('H');
            case REPORT_STATISTICS_BODY -> messageType.value('R');
            case REPORT_TRAILER_BODY -> messageType.value('T');
        }
    }

    /**
     * Decodes the case a MessageType selects.
     *
     * @param messageType the field its holder read before this branch
     * @param data   the buffer to decode from
     * @param offset the index of this branch's first byte
     * @param end    the index just past the last byte this branch may read
     * @return true when the key selects a case and its record decoded
     */
    public boolean parseFrom(MessageTypeField messageType, byte[] data, int offset, int end) {
        clear();
        Case chosen = caseFor(messageType);
        if (chosen == null) {
            return false;
        }
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    /**
     * Returns the ReportHeaderBody case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public ReportHeaderBody reportHeaderBody() {
        return reportHeaderBody;
    }

    /**
     * Returns the ReportStatisticsBody case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public ReportStatisticsBody reportStatisticsBody() {
        return reportStatisticsBody;
    }

    /**
     * Returns the ReportTrailerBody case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public ReportTrailerBody reportTrailerBody() {
        return reportTrailerBody;
    }

    /**
     * Returns the record of the selected case.
     *
     * @return the selected case's record
     */
    public GroupEntry entry() {
        return switch (selected) {
            case REPORT_HEADER_BODY -> reportHeaderBody;
            case REPORT_STATISTICS_BODY -> reportStatisticsBody;
            case REPORT_TRAILER_BODY -> reportTrailerBody;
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
            case REPORT_HEADER_BODY -> { }
            case REPORT_STATISTICS_BODY -> declared(runs, offset, ReportStatisticsBody.padding());
            case REPORT_TRAILER_BODY -> declared(runs, offset, ReportTrailerBody.padding());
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
        reportHeaderBody.clear();
        reportStatisticsBody.clear();
        reportTrailerBody.clear();
        selected = Case.REPORT_HEADER_BODY;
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
        return other instanceof ReportBody branch && branch.selected == selected ? entry().diffFields(branch.entry()) : fields();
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
        return this == other || other instanceof ReportBody branch && branch.selected == selected && branch.entry().equals(entry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(selected, entry());
    }
}
