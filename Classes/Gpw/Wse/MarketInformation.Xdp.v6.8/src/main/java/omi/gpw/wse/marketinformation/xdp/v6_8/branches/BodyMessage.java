package omi.gpw.wse.marketinformation.xdp.v6_8.branches;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.InternalMsgTypeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.structs.Kid;
import omi.gpw.wse.marketinformation.xdp.v6_8.structs.MarketConditions;
import omi.gpw.wse.marketinformation.xdp.v6_8.structs.TreasuryBondFuturesData;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.GroupEntry;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.PrintOptions;

/**
 * The BodyMessage branch: one of 3 records of 220 bytes, chosen by the InternalMsgType its holder reads before it.
 *
 * <p>Branch</p>
 *
 * <p>A case's own rules, such as one scaling its digits, are not applied: each case holds its fields as they arrive.</p>
 */
public final class BodyMessage implements GroupEntry {

    /**
     * This branch's fixed width on the wire, whichever case it holds.
     */
    public static final int BYTE_LENGTH = 220;

    /**
     * This branch's declared name.
     */
    public static final String NAME = "BodyMessage";

    /**
     * The cases of this branch, in the order their rules are tried.
     */
    public enum Case {
        /**
         * Selected when its holder's InternalMsgType is 02.
         */
        TREASURY_BOND_FUTURES_DATA,
        /**
         * Selected when its holder's InternalMsgType is 03.
         */
        KID,
        /**
         * Selected when its holder's InternalMsgType is 04, or when its holder's InternalMsgType is 05.
         */
        MARKET_CONDITIONS
    }

    private final TreasuryBondFuturesData treasuryBondFuturesData = new TreasuryBondFuturesData();
    private final Kid kid = new Kid();
    private final MarketConditions marketConditions = new MarketConditions();
    private Case selected = Case.TREASURY_BOND_FUTURES_DATA;

    /**
     * Returns the case this branch holds: the one its rules selected, or the one last chosen.
     *
     * @return the selected case
     */
    public Case selected() {
        return selected;
    }

    /**
     * Chooses the case to encode. Its holder writes the InternalMsgType that selects it, so its bytes select it again.
     *
     * @param value the case
     */
    public void select(Case value) {
        selected = Objects.requireNonNull(value, "value");
    }

    /**
     * Returns the case a InternalMsgType selects, rules tried in order.
     *
     * @param internalMsgType the field its holder read before this branch
     * @return the selected case, or null when it selects none
     */
    public static Case caseFor(InternalMsgTypeField internalMsgType) {
        if ("02".equals(internalMsgType.value())) {
            return Case.TREASURY_BOND_FUTURES_DATA;
        }
        if ("03".equals(internalMsgType.value())) {
            return Case.KID;
        }
        if ("04".equals(internalMsgType.value())) {
            return Case.MARKET_CONDITIONS;
        }
        if ("05".equals(internalMsgType.value())) {
            return Case.MARKET_CONDITIONS;
        }
        return null;
    }

    /**
     * Writes the InternalMsgType that selects the case this branch holds.
     *
     * @param internalMsgType the field its holder writes before this branch
     */
    public void writeKey(InternalMsgTypeField internalMsgType) {
        switch (selected) {
            case TREASURY_BOND_FUTURES_DATA -> internalMsgType.value("02");
            case KID -> internalMsgType.value("03");
            case MARKET_CONDITIONS -> internalMsgType.value("04");
        }
    }

    /**
     * Decodes the case a InternalMsgType selects.
     *
     * @param internalMsgType the field its holder read before this branch
     * @param data   the buffer to decode from
     * @param offset the index of this branch's first byte
     * @param end    the index just past the last byte this branch may read
     * @return true when the key selects a case and its record decoded
     */
    public boolean parseFrom(InternalMsgTypeField internalMsgType, byte[] data, int offset, int end) {
        clear();
        Case chosen = caseFor(internalMsgType);
        if (chosen == null) {
            return false;
        }
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    /**
     * Returns the TreasuryBondFuturesData case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public TreasuryBondFuturesData treasuryBondFuturesData() {
        return treasuryBondFuturesData;
    }

    /**
     * Returns the Kid case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public Kid kid() {
        return kid;
    }

    /**
     * Returns the MarketConditions case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public MarketConditions marketConditions() {
        return marketConditions;
    }

    /**
     * Returns the record of the selected case.
     *
     * @return the selected case's record
     */
    public GroupEntry entry() {
        return switch (selected) {
            case TREASURY_BOND_FUTURES_DATA -> treasuryBondFuturesData;
            case KID -> kid;
            case MARKET_CONDITIONS -> marketConditions;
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
            case TREASURY_BOND_FUTURES_DATA -> declared(runs, offset, TreasuryBondFuturesData.padding());
            case KID -> { }
            case MARKET_CONDITIONS -> declared(runs, offset, MarketConditions.padding());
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
        treasuryBondFuturesData.clear();
        kid.clear();
        marketConditions.clear();
        selected = Case.TREASURY_BOND_FUTURES_DATA;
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
        return other instanceof BodyMessage branch && branch.selected == selected ? entry().diffFields(branch.entry()) : fields();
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
        return this == other || other instanceof BodyMessage branch && branch.selected == selected && branch.entry().equals(entry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(selected, entry());
    }
}
