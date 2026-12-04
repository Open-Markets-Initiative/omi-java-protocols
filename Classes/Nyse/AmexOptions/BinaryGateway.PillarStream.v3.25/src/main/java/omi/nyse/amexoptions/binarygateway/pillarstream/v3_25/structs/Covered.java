package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.AuctionIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.BitfieldOrderInstructionsField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.ClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.LegOpenCloseField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MinQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MpSubIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.OrderQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.OrigClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.PriceField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.SymbolIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.UserDataField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.structs.SubMsgHeader;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.GroupEntry;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.PrintOptions;

/**
 * The Covered record a message holds.
 *
 * <p>Covered</p>
 */
public final class Covered implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "Covered";

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Market maker identifier required for market maker capacity
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * Customer-defined trading desk or entity identifier
     */
    private final MpSubIdField mpSubId = new MpSubIdField();

    /**
     * Client order identifier unique per Username and MPID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Original client order ID for cancel/replace; zero for new orders
     */
    private final OrigClOrdIdField origClOrdId = new OrigClOrdIdField();

    /**
     * Order instructions, attributes, and modifiers for single-leg and complex options.
     */
    private final BitfieldOrderInstructionsField bitfieldOrderInstructions = new BitfieldOrderInstructionsField();

    /**
     * Order price; net limit price for complex orders
     */
    private final PriceField price = new PriceField();

    /**
     * Total order quantity
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Minimum execution quantity; must be zero for complex orders
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * Customer-defined free text with restricted ASCII characters
     */
    private final UserDataField userData = new UserDataField();

    /**
     * Per-leg open or close indicators for complex orders only
     */
    private final LegOpenCloseField legOpenClose = new LegOpenCloseField();

    /**
     * CUBE auction identifier for GTX responses; zero if not used
     */
    private final AuctionIdField auctionId = new AuctionIdField();

    /**
     * Pillar Stream Sub Message Item Header
     */
    private final SubMsgHeader subMsgHeader = new SubMsgHeader();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(subMsgHeader.fields(), List.<Field>of(symbolId), List.<Field>of(mpid), List.<Field>of(marketMaker), List.<Field>of(mpSubId), List.<Field>of(clOrdId), List.<Field>of(origClOrdId), List.<Field>of(bitfieldOrderInstructions), List.<Field>of(price), List.<Field>of(orderQty), List.<Field>of(minQty), List.<Field>of(userData), List.<Field>of(legOpenClose), List.<Field>of(auctionId)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the SymbolId field
     */
    public SymbolIdField symbolId() {
        return symbolId;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * @return the MarketMaker field
     */
    public MarketMakerField marketMaker() {
        return marketMaker;
    }

    /**
     * Customer-defined trading desk or entity identifier
     *
     * @return the MpSubId field
     */
    public MpSubIdField mpSubId() {
        return mpSubId;
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * Original client order ID for cancel/replace; zero for new orders
     *
     * @return the OrigClOrdId field
     */
    public OrigClOrdIdField origClOrdId() {
        return origClOrdId;
    }

    /**
     * Order instructions, attributes, and modifiers for single-leg and complex options.
     *
     * @return the BitfieldOrderInstructions field
     */
    public BitfieldOrderInstructionsField bitfieldOrderInstructions() {
        return bitfieldOrderInstructions;
    }

    /**
     * Order price; net limit price for complex orders
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Total order quantity
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Minimum execution quantity; must be zero for complex orders
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * Customer-defined free text with restricted ASCII characters
     *
     * @return the UserData field
     */
    public UserDataField userData() {
        return userData;
    }

    /**
     * Per-leg open or close indicators for complex orders only
     *
     * @return the LegOpenClose field
     */
    public LegOpenCloseField legOpenClose() {
        return legOpenClose;
    }

    /**
     * CUBE auction identifier for GTX responses; zero if not used
     *
     * @return the AuctionId field
     */
    public AuctionIdField auctionId() {
        return auctionId;
    }

    /**
     * Pillar Stream Sub Message Item Header
     *
     * @return the SubMsgHeader record
     */
    public SubMsgHeader subMsgHeader() {
        return subMsgHeader;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!subMsgHeader.parseFrom(data, cursor, end - 96)) {
            return false;
        }
        cursor += subMsgHeader.byteLength();
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!mpSubId.parse(data, cursor)) {
            return false;
        }
        cursor += MpSubIdField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!origClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigClOrdIdField.BYTE_LENGTH;
        if (!bitfieldOrderInstructions.parse(data, cursor)) {
            return false;
        }
        cursor += BitfieldOrderInstructionsField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!userData.parse(data, cursor)) {
            return false;
        }
        cursor += UserDataField.BYTE_LENGTH;
        if (!legOpenClose.parse(data, cursor)) {
            return false;
        }
        cursor += LegOpenCloseField.BYTE_LENGTH;
        return auctionId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = subMsgHeader.encode(data, cursor);
        cursor = symbolId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = mpSubId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = origClOrdId.encode(data, cursor);
        cursor = bitfieldOrderInstructions.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = userData.encode(data, cursor);
        cursor = legOpenClose.encode(data, cursor);
        cursor = auctionId.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        subMsgHeader.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SymbolId" -> Optional.of(symbolId);
            case "Mpid" -> Optional.of(mpid);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "MpSubId" -> Optional.of(mpSubId);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "OrigClOrdId" -> Optional.of(origClOrdId);
            case "BitfieldOrderInstructions" -> Optional.of(bitfieldOrderInstructions);
            case "Price" -> Optional.of(price);
            case "OrderQty" -> Optional.of(orderQty);
            case "MinQty" -> Optional.of(minQty);
            case "UserData" -> Optional.of(userData);
            case "LegOpenClose" -> Optional.of(legOpenClose);
            case "AuctionId" -> Optional.of(auctionId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof Covered message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Covered message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
