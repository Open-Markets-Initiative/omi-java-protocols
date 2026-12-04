package omi.euronext.optiq.orderentrygateway.sbe.v4_13.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.ClMsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.ClientOrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.ContractSymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.EscbMembershipField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.ExecutionWithinFirmShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.LisTransactionIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.MessagePriceNotationField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.MifidIndicatorsField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.PriceField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.QuantityField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.SendingTimeField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.StrategyCodeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.WholesaleSideField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.fields.WholesaleTradeTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.structs.WholesaleClientGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.structs.WholesaleLegsGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v4_13.types.PrintOptions;

/**
 * Represents the NewWholesaleOrderMessage message from the OrderEntryGateway protocol.
 *
 * <p>NewWholesaleOrderMessage</p>
 */
public final class NewWholesaleOrderMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Wholesale Order Message";

    /**
     * clMsgSeqNum
     */
    private final ClMsgSeqNumField clMsgSeqNum = new ClMsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * sendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * clientOrderID
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * contractSymbolIndex
     */
    private final ContractSymbolIndexField contractSymbolIndex = new ContractSymbolIndexField();

    /**
     * wholesaleTradeType
     */
    private final WholesaleTradeTypeField wholesaleTradeType = new WholesaleTradeTypeField();

    /**
     * lISTransactionID
     */
    private final LisTransactionIdField lisTransactionId = new LisTransactionIdField();

    /**
     * strategyCode
     */
    private final StrategyCodeOptionalField strategyCodeOptional = new StrategyCodeOptionalField();

    /**
     * price
     */
    private final PriceField price = new PriceField();

    /**
     * quantity
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * executionWithinFirmShortCode
     */
    private final ExecutionWithinFirmShortCodeField executionWithinFirmShortCode = new ExecutionWithinFirmShortCodeField();

    /**
     * MiFIDIndicators_set bit set
     */
    private final MifidIndicatorsField mifidIndicators = new MifidIndicatorsField();

    /**
     * wholesaleSide
     */
    private final WholesaleSideField wholesaleSide = new WholesaleSideField();

    /**
     * eSCBMembership
     */
    private final EscbMembershipField escbMembership = new EscbMembershipField();

    /**
     * messagePriceNotation
     */
    private final MessagePriceNotationField messagePriceNotation = new MessagePriceNotationField();

    /**
     * WholesaleLegsRep Block
     */
    private final WholesaleLegsGroups wholesaleLegsGroups = new WholesaleLegsGroups();

    /**
     * WholesaleClientRep Block
     */
    private final WholesaleClientGroups wholesaleClientGroups = new WholesaleClientGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clMsgSeqNum, firmId, sendingTime, clientOrderId, contractSymbolIndex, wholesaleTradeType, lisTransactionId, strategyCodeOptional, price, quantity, executionWithinFirmShortCode, mifidIndicators, wholesaleSide, escbMembership, messagePriceNotation);

    private byte[] buffer;

    private boolean decoded;

    /**
     * clMsgSeqNum
     *
     * @return the ClMsgSeqNum field
     */
    public ClMsgSeqNumField clMsgSeqNum() {
        return clMsgSeqNum;
    }

    /**
     * firmID
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * sendingTime
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * clientOrderID
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * contractSymbolIndex
     *
     * @return the ContractSymbolIndex field
     */
    public ContractSymbolIndexField contractSymbolIndex() {
        return contractSymbolIndex;
    }

    /**
     * wholesaleTradeType
     *
     * @return the WholesaleTradeType field
     */
    public WholesaleTradeTypeField wholesaleTradeType() {
        return wholesaleTradeType;
    }

    /**
     * lISTransactionID
     *
     * @return the LisTransactionId field
     */
    public LisTransactionIdField lisTransactionId() {
        return lisTransactionId;
    }

    /**
     * strategyCode
     *
     * @return the StrategyCodeOptional field
     */
    public StrategyCodeOptionalField strategyCodeOptional() {
        return strategyCodeOptional;
    }

    /**
     * price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * quantity
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the ExecutionWithinFirmShortCode field
     */
    public ExecutionWithinFirmShortCodeField executionWithinFirmShortCode() {
        return executionWithinFirmShortCode;
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the MifidIndicators field
     */
    public MifidIndicatorsField mifidIndicators() {
        return mifidIndicators;
    }

    /**
     * wholesaleSide
     *
     * @return the WholesaleSide field
     */
    public WholesaleSideField wholesaleSide() {
        return wholesaleSide;
    }

    /**
     * eSCBMembership
     *
     * @return the EscbMembership field
     */
    public EscbMembershipField escbMembership() {
        return escbMembership;
    }

    /**
     * messagePriceNotation
     *
     * @return the MessagePriceNotation field
     */
    public MessagePriceNotationField messagePriceNotation() {
        return messagePriceNotation;
    }

    /**
     * WholesaleLegsRep Block
     *
     * @return the WholesaleLegsGroups record
     */
    public WholesaleLegsGroups wholesaleLegsGroups() {
        return wholesaleLegsGroups;
    }

    /**
     * WholesaleClientRep Block
     *
     * @return the WholesaleClientGroups record
     */
    public WholesaleClientGroups wholesaleClientGroups() {
        return wholesaleClientGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + wholesaleLegsGroups.byteLength() - WholesaleLegsGroups.MINIMUM_BYTE_LENGTH + wholesaleClientGroups.byteLength() - WholesaleClientGroups.MINIMUM_BYTE_LENGTH;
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
        return Optional.ofNullable(sendingTime.value());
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

        int cursor = offset;
        if (!clMsgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ClMsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!contractSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSymbolIndexField.BYTE_LENGTH;
        if (!wholesaleTradeType.parse(data, cursor)) {
            return false;
        }
        cursor += WholesaleTradeTypeField.BYTE_LENGTH;
        if (!lisTransactionId.parse(data, cursor)) {
            return false;
        }
        cursor += LisTransactionIdField.BYTE_LENGTH;
        if (!strategyCodeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyCodeOptionalField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!executionWithinFirmShortCode.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionWithinFirmShortCodeField.BYTE_LENGTH;
        if (!mifidIndicators.parse(data, cursor)) {
            return false;
        }
        cursor += MifidIndicatorsField.BYTE_LENGTH;
        if (!wholesaleSide.parse(data, cursor)) {
            return false;
        }
        cursor += WholesaleSideField.BYTE_LENGTH;
        if (!escbMembership.parse(data, cursor)) {
            return false;
        }
        cursor += EscbMembershipField.BYTE_LENGTH;
        if (!messagePriceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MessagePriceNotationField.BYTE_LENGTH;
        if (!wholesaleLegsGroups.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += wholesaleLegsGroups.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!wholesaleClientGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += wholesaleClientGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = clMsgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = contractSymbolIndex.encode(data, cursor);
        cursor = wholesaleTradeType.encode(data, cursor);
        cursor = lisTransactionId.encode(data, cursor);
        cursor = strategyCodeOptional.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = executionWithinFirmShortCode.encode(data, cursor);
        cursor = mifidIndicators.encode(data, cursor);
        cursor = wholesaleSide.encode(data, cursor);
        cursor = escbMembership.encode(data, cursor);
        cursor = messagePriceNotation.encode(data, cursor);
        cursor = wholesaleLegsGroups.encode(data, cursor);
        cursor = wholesaleClientGroups.encode(data, cursor);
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
        wholesaleLegsGroups.clear();
        wholesaleClientGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!wholesaleLegsGroups.isRecognized()) {
            return false;
        }
        return wholesaleClientGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!wholesaleLegsGroups.isValid()) {
            return false;
        }
        if (!wholesaleClientGroups.isValid()) {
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
        if (!clMsgSeqNum.isDecoded()) {
            return Optional.of(clMsgSeqNum);
        }
        if (!firmId.isDecoded()) {
            return Optional.of(firmId);
        }
        if (!sendingTime.isDecoded()) {
            return Optional.of(sendingTime);
        }
        if (!clientOrderId.isDecoded()) {
            return Optional.of(clientOrderId);
        }
        if (!contractSymbolIndex.isDecoded()) {
            return Optional.of(contractSymbolIndex);
        }
        if (!wholesaleTradeType.isDecoded()) {
            return Optional.of(wholesaleTradeType);
        }
        if (!lisTransactionId.isDecoded()) {
            return Optional.of(lisTransactionId);
        }
        if (!strategyCodeOptional.isDecoded()) {
            return Optional.of(strategyCodeOptional);
        }
        if (!price.isDecoded()) {
            return Optional.of(price);
        }
        if (!quantity.isDecoded()) {
            return Optional.of(quantity);
        }
        if (!executionWithinFirmShortCode.isDecoded()) {
            return Optional.of(executionWithinFirmShortCode);
        }
        if (!mifidIndicators.isDecoded()) {
            return Optional.of(mifidIndicators);
        }
        if (!wholesaleSide.isDecoded()) {
            return Optional.of(wholesaleSide);
        }
        if (!escbMembership.isDecoded()) {
            return Optional.of(escbMembership);
        }
        if (!messagePriceNotation.isDecoded()) {
            return Optional.of(messagePriceNotation);
        }
        if (!wholesaleLegsGroups.isDecoded()) {
            return wholesaleLegsGroups.failedAt();
        }
        if (!wholesaleClientGroups.isDecoded()) {
            return wholesaleClientGroups.failedAt();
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
            case "ClMsgSeqNum" -> Optional.of(clMsgSeqNum);
            case "FirmId" -> Optional.of(firmId);
            case "SendingTime" -> Optional.of(sendingTime);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "ContractSymbolIndex" -> Optional.of(contractSymbolIndex);
            case "WholesaleTradeType" -> Optional.of(wholesaleTradeType);
            case "LisTransactionId" -> Optional.of(lisTransactionId);
            case "StrategyCodeOptional" -> Optional.of(strategyCodeOptional);
            case "Price" -> Optional.of(price);
            case "Quantity" -> Optional.of(quantity);
            case "ExecutionWithinFirmShortCode" -> Optional.of(executionWithinFirmShortCode);
            case "MifidIndicators" -> Optional.of(mifidIndicators);
            case "WholesaleSide" -> Optional.of(wholesaleSide);
            case "EscbMembership" -> Optional.of(escbMembership);
            case "MessagePriceNotation" -> Optional.of(messagePriceNotation);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewWholesaleOrderMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(wholesaleLegsGroups.diffFields(message.wholesaleLegsGroups));
        changed.addAll(wholesaleClientGroups.diffFields(message.wholesaleClientGroups));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            wholesaleLegsGroups.toFormattedString(builder, options);
            builder.append(", ");
            wholesaleClientGroups.toFormattedString(builder, options);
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
        wholesaleLegsGroups.toFormattedString(builder, nested);
        wholesaleClientGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof NewWholesaleOrderMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && wholesaleLegsGroups.equals(message.wholesaleLegsGroups) && wholesaleClientGroups.equals(message.wholesaleClientGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, wholesaleLegsGroups, wholesaleClientGroups);
    }
}
