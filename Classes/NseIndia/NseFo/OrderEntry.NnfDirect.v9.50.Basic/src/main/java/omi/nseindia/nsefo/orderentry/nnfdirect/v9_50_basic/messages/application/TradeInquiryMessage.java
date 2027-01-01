package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BuyAccountNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BuyBrokerIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BuyOpenCloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BuyPanField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.FillNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.FillPriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.FillQuantityField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.MktTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.RequestedByField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.SellAccountNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.SellBrokerIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.SellOpenCloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.SellPanField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.TokenNoField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.TraderIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.structs.ContractDesc;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.PrintOptions;

/**
 * Represents the TradeInquiryMessage message from the OrderEntry protocol.
 *
 * <p>Trade modification and cancellation requests in the shared trade structure, which the exchange also answers in (TRADE_CANCEL_OUT 5441, TRADE_ERROR 2223). Transaction Code in the header names the operation</p>
 */
public final class TradeInquiryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 194;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Inquiry Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 46, 4, 86, 24, 110, 2, 112, 2, 134, 60 };

    /**
     * Token number of the contract the order was placed for
     */
    private final TokenNoField tokenNo = new TokenNoField();

    /**
     * Number of the trade
     */
    private final FillNumberField fillNumber = new FillNumberField();

    /**
     * Quantity traded
     */
    private final FillQuantityField fillQuantity = new FillQuantityField();

    /**
     * Price the trade occurred at
     */
    private final FillPriceField fillPrice = new FillPriceField();

    /**
     * Market the trade belongs to
     */
    private final MktTypeField mktType = new MktTypeField();

    /**
     * Whether the buy opens or closes a position
     */
    private final BuyOpenCloseField buyOpenClose = new BuyOpenCloseField();

    /**
     * Trading member Id on the buy side
     */
    private final BuyBrokerIdField buyBrokerId = new BuyBrokerIdField();

    /**
     * Trading member Id on the sell side
     */
    private final SellBrokerIdField sellBrokerId = new SellBrokerIdField();

    /**
     * Trader Id of the connected user
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Which side requested the change
     */
    private final RequestedByField requestedBy = new RequestedByField();

    /**
     * Whether the sell opens or closes a position
     */
    private final SellOpenCloseField sellOpenClose = new SellOpenCloseField();

    /**
     * Account number on the buy side
     */
    private final BuyAccountNumberField buyAccountNumber = new BuyAccountNumberField();

    /**
     * Account number on the sell side
     */
    private final SellAccountNumberField sellAccountNumber = new SellAccountNumberField();

    /**
     * Permanent account number on the buy side
     */
    private final BuyPanField buyPan = new BuyPanField();

    /**
     * Permanent account number on the sell side
     */
    private final SellPanField sellPan = new SellPanField();

    /**
     * CONTRACT_DESC
     */
    private final ContractDesc contractDesc = new ContractDesc();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(tokenNo), contractDesc.fields(), List.<Field>of(fillNumber), List.<Field>of(fillQuantity), List.<Field>of(fillPrice), List.<Field>of(mktType), List.<Field>of(buyOpenClose), List.<Field>of(buyBrokerId), List.<Field>of(sellBrokerId), List.<Field>of(traderId), List.<Field>of(requestedBy), List.<Field>of(sellOpenClose), List.<Field>of(buyAccountNumber), List.<Field>of(sellAccountNumber), List.<Field>of(buyPan), List.<Field>of(sellPan)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the contract the order was placed for
     *
     * @return the TokenNo field
     */
    public TokenNoField tokenNo() {
        return tokenNo;
    }

    /**
     * Number of the trade
     *
     * @return the FillNumber field
     */
    public FillNumberField fillNumber() {
        return fillNumber;
    }

    /**
     * Quantity traded
     *
     * @return the FillQuantity field
     */
    public FillQuantityField fillQuantity() {
        return fillQuantity;
    }

    /**
     * Price the trade occurred at
     *
     * @return the FillPrice field
     */
    public FillPriceField fillPrice() {
        return fillPrice;
    }

    /**
     * Market the trade belongs to
     *
     * @return the MktType field
     */
    public MktTypeField mktType() {
        return mktType;
    }

    /**
     * Whether the buy opens or closes a position
     *
     * @return the BuyOpenClose field
     */
    public BuyOpenCloseField buyOpenClose() {
        return buyOpenClose;
    }

    /**
     * Trading member Id on the buy side
     *
     * @return the BuyBrokerId field
     */
    public BuyBrokerIdField buyBrokerId() {
        return buyBrokerId;
    }

    /**
     * Trading member Id on the sell side
     *
     * @return the SellBrokerId field
     */
    public SellBrokerIdField sellBrokerId() {
        return sellBrokerId;
    }

    /**
     * Trader Id of the connected user
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Which side requested the change
     *
     * @return the RequestedBy field
     */
    public RequestedByField requestedBy() {
        return requestedBy;
    }

    /**
     * Whether the sell opens or closes a position
     *
     * @return the SellOpenClose field
     */
    public SellOpenCloseField sellOpenClose() {
        return sellOpenClose;
    }

    /**
     * Account number on the buy side
     *
     * @return the BuyAccountNumber field
     */
    public BuyAccountNumberField buyAccountNumber() {
        return buyAccountNumber;
    }

    /**
     * Account number on the sell side
     *
     * @return the SellAccountNumber field
     */
    public SellAccountNumberField sellAccountNumber() {
        return sellAccountNumber;
    }

    /**
     * Permanent account number on the buy side
     *
     * @return the BuyPan field
     */
    public BuyPanField buyPan() {
        return buyPan;
    }

    /**
     * Permanent account number on the sell side
     *
     * @return the SellPan field
     */
    public SellPanField sellPan() {
        return sellPan;
    }

    /**
     * CONTRACT_DESC
     *
     * @return the ContractDesc record
     */
    public ContractDesc contractDesc() {
        return contractDesc;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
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
        if (!tokenNo.parse(data, cursor)) {
            return false;
        }
        cursor += TokenNoField.BYTE_LENGTH;
        if (!contractDesc.parseFrom(data, cursor, end - 162)) {
            return false;
        }
        cursor += contractDesc.byteLength();
        if (!fillNumber.parse(data, cursor)) {
            return false;
        }
        cursor += FillNumberField.BYTE_LENGTH;
        if (!fillQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += FillQuantityField.BYTE_LENGTH;
        if (!fillPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FillPriceField.BYTE_LENGTH;
        if (!mktType.parse(data, cursor)) {
            return false;
        }
        cursor += MktTypeField.BYTE_LENGTH;
        if (!buyOpenClose.parse(data, cursor)) {
            return false;
        }
        cursor += BuyOpenCloseField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!buyBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BuyBrokerIdField.BYTE_LENGTH;
        if (!sellBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += SellBrokerIdField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!requestedBy.parse(data, cursor)) {
            return false;
        }
        cursor += RequestedByField.BYTE_LENGTH;
        if (!sellOpenClose.parse(data, cursor)) {
            return false;
        }
        cursor += SellOpenCloseField.BYTE_LENGTH;
        if (!buyAccountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BuyAccountNumberField.BYTE_LENGTH;
        if (!sellAccountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SellAccountNumberField.BYTE_LENGTH;
        cursor += 28; // padding
        if (!buyPan.parse(data, cursor)) {
            return false;
        }
        cursor += BuyPanField.BYTE_LENGTH;
        if (!sellPan.parse(data, cursor)) {
            return false;
        }
        cursor += SellPanField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = tokenNo.encode(data, cursor);
        cursor = contractDesc.encode(data, cursor);
        cursor = fillNumber.encode(data, cursor);
        cursor = fillQuantity.encode(data, cursor);
        cursor = fillPrice.encode(data, cursor);
        cursor = mktType.encode(data, cursor);
        cursor = buyOpenClose.encode(data, cursor);
        if (buffer != null && buffer.length >= 50) {
            System.arraycopy(buffer, 46, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = buyBrokerId.encode(data, cursor);
        cursor = sellBrokerId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = requestedBy.encode(data, cursor);
        cursor = sellOpenClose.encode(data, cursor);
        cursor = buyAccountNumber.encode(data, cursor);
        cursor = sellAccountNumber.encode(data, cursor);
        if (buffer != null && buffer.length >= 114) {
            System.arraycopy(buffer, 86, data, cursor, 28); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 28, (byte) 0); // padding
        }
        cursor += 28;
        cursor = buyPan.encode(data, cursor);
        cursor = sellPan.encode(data, cursor);
        if (buffer != null && buffer.length >= 194) {
            System.arraycopy(buffer, 134, data, cursor, 60); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 60, (byte) 0); // padding
        }
        cursor += 60;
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
        contractDesc.clear();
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
            case "TokenNo" -> Optional.of(tokenNo);
            case "FillNumber" -> Optional.of(fillNumber);
            case "FillQuantity" -> Optional.of(fillQuantity);
            case "FillPrice" -> Optional.of(fillPrice);
            case "MktType" -> Optional.of(mktType);
            case "BuyOpenClose" -> Optional.of(buyOpenClose);
            case "BuyBrokerId" -> Optional.of(buyBrokerId);
            case "SellBrokerId" -> Optional.of(sellBrokerId);
            case "TraderId" -> Optional.of(traderId);
            case "RequestedBy" -> Optional.of(requestedBy);
            case "SellOpenClose" -> Optional.of(sellOpenClose);
            case "BuyAccountNumber" -> Optional.of(buyAccountNumber);
            case "SellAccountNumber" -> Optional.of(sellAccountNumber);
            case "BuyPan" -> Optional.of(buyPan);
            case "SellPan" -> Optional.of(sellPan);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeInquiryMessage message)) {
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
        if (!(other instanceof TradeInquiryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
