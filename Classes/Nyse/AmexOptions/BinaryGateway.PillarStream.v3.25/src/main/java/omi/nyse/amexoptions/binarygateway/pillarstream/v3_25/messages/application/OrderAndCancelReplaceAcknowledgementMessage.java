package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.AckTypeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.AuctionIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.BitfieldFlowIndicatorField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.BitfieldOrderInstructionsField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.ClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.LeavesQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.LegOpenCloseField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MinQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MpSubIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.OrderIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.OrderQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.OrigClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.PreLiquidityIndicatorField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.PriceField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.ReasonCodeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.SymbolIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.TransactTimeTimestampField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.UserDataField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.WorkingAwayFromDisplayField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.fields.WorkingPriceField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.structs.OptionalOrderAddOn;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.PrintOptions;

/**
 * Represents the OrderAndCancelReplaceAcknowledgementMessage message from the BinaryGateway protocol.
 *
 * <p>Order and Cancel/Replace Acknowledgement Message</p>
 */
public final class OrderAndCancelReplaceAcknowledgementMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 133;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order And Cancel Replace Acknowledgement Message";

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
     * Exchange application time
     */
    private final TransactTimeTimestampField transactTimeTimestamp = new TransactTimeTimestampField();

    /**
     * Exchange-assigned identifier of the most recent order
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Remaining quantity open on the order
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Current working price, which may differ from display price
     */
    private final WorkingPriceField workingPrice = new WorkingPriceField();

    /**
     * Indicates whether working price differs from display price
     */
    private final WorkingAwayFromDisplayField workingAwayFromDisplay = new WorkingAwayFromDisplayField();

    /**
     * Pre-liquidity status indicator
     */
    private final PreLiquidityIndicatorField preLiquidityIndicator = new PreLiquidityIndicatorField();

    /**
     * Matching engine reason code qualifying the event
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Acknowledgement event type
     */
    private final AckTypeField ackType = new AckTypeField();

    /**
     * Indicates whether the inbound message was throttled
     */
    private final BitfieldFlowIndicatorField bitfieldFlowIndicator = new BitfieldFlowIndicatorField();

    /**
     * Per-leg open or close indicators for complex orders only
     */
    private final LegOpenCloseField legOpenClose = new LegOpenCloseField();

    /**
     * CUBE auction identifier for GTX responses; zero if not used
     */
    private final AuctionIdField auctionId = new AuctionIdField();

    /**
     * OptionalOrderAddOn
     */
    private final OptionalOrderAddOn optionalOrderAddOn = new OptionalOrderAddOn();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolId, mpid, marketMaker, mpSubId, clOrdId, origClOrdId, bitfieldOrderInstructions, price, orderQty, minQty, userData, transactTimeTimestamp, orderId, leavesQty, workingPrice, workingAwayFromDisplay, preLiquidityIndicator, reasonCode, ackType, bitfieldFlowIndicator, legOpenClose, auctionId);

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
     * Exchange application time
     *
     * @return the TransactTimeTimestamp field
     */
    public TransactTimeTimestampField transactTimeTimestamp() {
        return transactTimeTimestamp;
    }

    /**
     * Exchange-assigned identifier of the most recent order
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Remaining quantity open on the order
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Current working price, which may differ from display price
     *
     * @return the WorkingPrice field
     */
    public WorkingPriceField workingPrice() {
        return workingPrice;
    }

    /**
     * Indicates whether working price differs from display price
     *
     * @return the WorkingAwayFromDisplay field
     */
    public WorkingAwayFromDisplayField workingAwayFromDisplay() {
        return workingAwayFromDisplay;
    }

    /**
     * Pre-liquidity status indicator
     *
     * @return the PreLiquidityIndicator field
     */
    public PreLiquidityIndicatorField preLiquidityIndicator() {
        return preLiquidityIndicator;
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Acknowledgement event type
     *
     * @return the AckType field
     */
    public AckTypeField ackType() {
        return ackType;
    }

    /**
     * Indicates whether the inbound message was throttled
     *
     * @return the BitfieldFlowIndicator field
     */
    public BitfieldFlowIndicatorField bitfieldFlowIndicator() {
        return bitfieldFlowIndicator;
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
     * OptionalOrderAddOn
     *
     * @return the OptionalOrderAddOn record
     */
    public OptionalOrderAddOn optionalOrderAddOn() {
        return optionalOrderAddOn;
    }

    /**
     * Returns whether the fields before the OptionalOrderAddOn put it on the wire.
     *
     * <p>Decode reads the OptionalOrderAddOn where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the OptionalOrderAddOn is on the wire
     */
    public boolean optionalOrderAddOnPresent() {
        return seqMsgLengthInputKnown && seqMsgLengthInput == 184L;
    }

    private long seqMsgLengthInput;

    private boolean seqMsgLengthInputGiven;

    private boolean seqMsgLengthInputKnown;

    /**
     * Gives this message the SeqMsgLength that the bytes around it state, which its rules read.
     *
     * <p>Where none is given, a decode takes it from the bytes it is handed, which this message must then fill. A given value is kept until another is given.</p>
     *
     * @param value the SeqMsgLength
     */
    public void seqMsgLengthInput(long value) {
        this.seqMsgLengthInput = value;
        this.seqMsgLengthInputGiven = true;
        this.seqMsgLengthInputKnown = true;
    }

    /**
     * Returns the SeqMsgLength this message's rules read: as given, or as its width stated it at its last decode.
     *
     * @return the SeqMsgLength, or empty when none is given or known
     */
    public OptionalLong seqMsgLengthInput() {
        return seqMsgLengthInputKnown ? OptionalLong.of(seqMsgLengthInput) : OptionalLong.empty();
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + (optionalOrderAddOnPresent() ? optionalOrderAddOn.byteLength() : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(transactTimeTimestamp.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        if (!seqMsgLengthInputGiven) {
            seqMsgLengthInput = (long) (end - offset) + 4L;
            seqMsgLengthInputKnown = true;
        }
        int cursor = offset;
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
        if (!transactTimeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeTimestampField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!workingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += WorkingPriceField.BYTE_LENGTH;
        if (!workingAwayFromDisplay.parse(data, cursor)) {
            return false;
        }
        cursor += WorkingAwayFromDisplayField.BYTE_LENGTH;
        if (!preLiquidityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += PreLiquidityIndicatorField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!ackType.parse(data, cursor)) {
            return false;
        }
        cursor += AckTypeField.BYTE_LENGTH;
        if (!bitfieldFlowIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BitfieldFlowIndicatorField.BYTE_LENGTH;
        if (!legOpenClose.parse(data, cursor)) {
            return false;
        }
        cursor += LegOpenCloseField.BYTE_LENGTH;
        if (!auctionId.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdField.BYTE_LENGTH;
        if (optionalOrderAddOnPresent()) {
            if (!optionalOrderAddOn.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += optionalOrderAddOn.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }

        return seqMsgLengthInputGiven || cursor == end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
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
        cursor = transactTimeTimestamp.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = workingPrice.encode(data, cursor);
        cursor = workingAwayFromDisplay.encode(data, cursor);
        cursor = preLiquidityIndicator.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = ackType.encode(data, cursor);
        cursor = bitfieldFlowIndicator.encode(data, cursor);
        cursor = legOpenClose.encode(data, cursor);
        cursor = auctionId.encode(data, cursor);
        if (optionalOrderAddOnPresent()) {
            cursor = optionalOrderAddOn.encode(data, cursor);
        }
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        optionalOrderAddOn.clear();
        this.seqMsgLengthInputKnown = seqMsgLengthInputGiven;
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
        return !optionalOrderAddOnPresent() || optionalOrderAddOn.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (optionalOrderAddOnPresent() && !optionalOrderAddOn.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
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
            case "TransactTimeTimestamp" -> Optional.of(transactTimeTimestamp);
            case "OrderId" -> Optional.of(orderId);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "WorkingPrice" -> Optional.of(workingPrice);
            case "WorkingAwayFromDisplay" -> Optional.of(workingAwayFromDisplay);
            case "PreLiquidityIndicator" -> Optional.of(preLiquidityIndicator);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "AckType" -> Optional.of(ackType);
            case "BitfieldFlowIndicator" -> Optional.of(bitfieldFlowIndicator);
            case "LegOpenClose" -> Optional.of(legOpenClose);
            case "AuctionId" -> Optional.of(auctionId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAndCancelReplaceAcknowledgementMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(optionalOrderAddOn.diffFields(message.optionalOrderAddOn));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
            if (optionalOrderAddOnPresent()) {
                builder.append(", ");
                optionalOrderAddOn.toFormattedString(builder, options);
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
        if (optionalOrderAddOnPresent()) {
            optionalOrderAddOn.toFormattedString(builder, nested);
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
        if (!(other instanceof OrderAndCancelReplaceAcknowledgementMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && optionalOrderAddOn.equals(message.optionalOrderAddOn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, optionalOrderAddOn);
    }
}
