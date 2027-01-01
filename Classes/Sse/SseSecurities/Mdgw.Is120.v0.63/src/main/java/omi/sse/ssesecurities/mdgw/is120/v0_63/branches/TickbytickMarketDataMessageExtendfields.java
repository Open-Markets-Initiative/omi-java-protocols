package omi.sse.ssesecurities.mdgw.is120.v0_63.branches;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MdstreamidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.structs.TickbytickOrderMarketDataExtensionFields;
import omi.sse.ssesecurities.mdgw.is120.v0_63.structs.TickbytickTradeMarketDataExtensionFields;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.GroupEntry;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * The TickbytickMarketDataMessageExtendfields branch: one of 2 records, each as wide as its own fields, chosen by the Mdstreamid its holder reads before it.
 *
 * <p>Branch</p>
 *
 * <p>A case's own rules, such as one scaling its digits, are not applied: each case holds its fields as they arrive.</p>
 */
public final class TickbytickMarketDataMessageExtendfields implements GroupEntry {

    /**
     * The width of this branch's narrowest case: the least it occupies on the wire.
     */
    public static final int MINIMUM_BYTE_LENGTH = 53;

    /**
     * This branch's declared name.
     */
    public static final String NAME = "TickbytickMarketDataMessageExtendfields";

    /**
     * The cases of this branch, in the order their rules are tried.
     */
    public enum Case {
        /**
         * Selected when its holder's Mdstreamid is MD211, or when its holder's Mdstreamid is MD212, or when its holder's Mdstreamid is MD213, or when its holder's Mdstreamid is MD214, or when its holder's Mdstreamid is MD215, or when its holder's Mdstreamid is MD216.
         */
        TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS,
        /**
         * Selected when its holder's Mdstreamid is MD217.
         */
        TICKBYTICK_TRADE_MARKET_DATA_EXTENSION_FIELDS
    }

    private final TickbytickOrderMarketDataExtensionFields tickbytickOrderMarketDataExtensionFields = new TickbytickOrderMarketDataExtensionFields();
    private final TickbytickTradeMarketDataExtensionFields tickbytickTradeMarketDataExtensionFields = new TickbytickTradeMarketDataExtensionFields();
    private Case selected = Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;

    /**
     * Returns the case this branch holds: the one its rules selected, or the one last chosen.
     *
     * @return the selected case
     */
    public Case selected() {
        return selected;
    }

    /**
     * Chooses the case to encode. Its holder writes the Mdstreamid that selects it, so its bytes select it again.
     *
     * @param value the case
     */
    public void select(Case value) {
        selected = Objects.requireNonNull(value, "value");
    }

    /**
     * Returns the case a Mdstreamid selects, rules tried in order.
     *
     * @param mdstreamid the field its holder read before this branch
     * @return the selected case, or null when it selects none
     */
    public static Case caseFor(MdstreamidField mdstreamid) {
        if ("MD211".equals(mdstreamid.value())) {
            return Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;
        }
        if ("MD212".equals(mdstreamid.value())) {
            return Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;
        }
        if ("MD213".equals(mdstreamid.value())) {
            return Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;
        }
        if ("MD214".equals(mdstreamid.value())) {
            return Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;
        }
        if ("MD215".equals(mdstreamid.value())) {
            return Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;
        }
        if ("MD216".equals(mdstreamid.value())) {
            return Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;
        }
        if ("MD217".equals(mdstreamid.value())) {
            return Case.TICKBYTICK_TRADE_MARKET_DATA_EXTENSION_FIELDS;
        }
        return null;
    }

    /**
     * Writes the Mdstreamid that selects the case this branch holds.
     *
     * @param mdstreamid the field its holder writes before this branch
     */
    public void writeKey(MdstreamidField mdstreamid) {
        switch (selected) {
            case TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS -> mdstreamid.value("MD211");
            case TICKBYTICK_TRADE_MARKET_DATA_EXTENSION_FIELDS -> mdstreamid.value("MD217");
        }
    }

    /**
     * Decodes the case a Mdstreamid selects.
     *
     * @param mdstreamid the field its holder read before this branch
     * @param data   the buffer to decode from
     * @param offset the index of this branch's first byte
     * @param end    the index just past the last byte this branch may read
     * @return true when the key selects a case and its record decoded
     */
    public boolean parseFrom(MdstreamidField mdstreamid, byte[] data, int offset, int end) {
        clear();
        Case chosen = caseFor(mdstreamid);
        if (chosen == null) {
            return false;
        }
        selected = chosen;
        return entry().parseFrom(data, offset, end);
    }

    /**
     * Returns the TickbytickOrderMarketDataExtensionFields case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public TickbytickOrderMarketDataExtensionFields tickbytickOrderMarketDataExtensionFields() {
        return tickbytickOrderMarketDataExtensionFields;
    }

    /**
     * Returns the TickbytickTradeMarketDataExtensionFields case's record, which holds this branch's bytes when it is selected.
     *
     * @return the case's record
     */
    public TickbytickTradeMarketDataExtensionFields tickbytickTradeMarketDataExtensionFields() {
        return tickbytickTradeMarketDataExtensionFields;
    }

    /**
     * Returns the record of the selected case.
     *
     * @return the selected case's record
     */
    public GroupEntry entry() {
        return switch (selected) {
            case TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS -> tickbytickOrderMarketDataExtensionFields;
            case TICKBYTICK_TRADE_MARKET_DATA_EXTENSION_FIELDS -> tickbytickTradeMarketDataExtensionFields;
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
        tickbytickOrderMarketDataExtensionFields.clear();
        tickbytickTradeMarketDataExtensionFields.clear();
        selected = Case.TICKBYTICK_ORDER_MARKET_DATA_EXTENSION_FIELDS;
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
        return other instanceof TickbytickMarketDataMessageExtendfields branch && branch.selected == selected ? entry().diffFields(branch.entry()) : fields();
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
        return this == other || other instanceof TickbytickMarketDataMessageExtendfields branch && branch.selected == selected && branch.entry().equals(entry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(selected, entry());
    }
}
