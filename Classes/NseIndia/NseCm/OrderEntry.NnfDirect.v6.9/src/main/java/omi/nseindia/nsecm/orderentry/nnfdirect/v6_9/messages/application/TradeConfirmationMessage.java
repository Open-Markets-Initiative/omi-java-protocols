package omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.branches.Gtd;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.AccountNumField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ActivityTimeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ActivityTypeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.AlgoIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BookTypeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BrokerIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.BuySellField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.DisclosedVolField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.DisclosedVolRemainingField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.FillNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.FillPriceField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.FillQtyField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.LastActivityReferenceField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.NewVolumeField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.OpBrokerIdField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.OpOrderNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.OriginalVolField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.PanField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.PriceField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ProClientField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.RemainingVolField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.ResponseOrderNumberField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.StAddtnlOrderFlagsField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.StOrderFlagsField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.TraderNumField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.VolFilledTodayField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.structs.SecInfo;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Message;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.PrintOptions;

/**
 * Represents the TradeConfirmationMessage message from the OrderEntry protocol.
 *
 * <p>Sent as ON_STOP_NOTIFICATION, TRADE_CONFIRMATION, TRADE_CANCEL_CONFIRM, TRADE_CANCEL_REJECT, and others</p>
 */
public final class TradeConfirmationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 188;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Confirmation Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 13, 1, 103, 1, 126, 2, 136, 1, 138, 50 };

    /**
     * Response Order Number
     */
    private final ResponseOrderNumberField responseOrderNumber = new ResponseOrderNumberField();

    /**
     * This field should contain the trading member ID
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * This field contains the trader’s or user ID
     */
    private final TraderNumField traderNum = new TraderNumField();

    /**
     * This field contains the Account Number or Client code
     */
    private final AccountNumField accountNum = new AccountNumField();

    /**
     * This field should specify whether the order is a buy or sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * This field contains the Original traded volume
     */
    private final OriginalVolField originalVol = new OriginalVolField();

    /**
     * This field should specify the quantity that has to be disclosed to the market
     */
    private final DisclosedVolField disclosedVol = new DisclosedVolField();

    /**
     * This field contains the volume remaining after trade(s)
     */
    private final RemainingVolField remainingVol = new RemainingVolField();

    /**
     * This field contains the disclosed volume remaining from the original disclosed volume after trade(s)
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * This field should contain the price at which the order is placed
     */
    private final PriceField price = new PriceField();

    /**
     * Flags packed into 2 bytes
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * This field should contain the trade number of the trade to be modified
     */
    private final FillNumberField fillNumber = new FillNumberField();

    /**
     * This field contains the traded volume
     */
    private final FillQtyField fillQty = new FillQtyField();

    /**
     * This field should contain the price at which the trade took place
     */
    private final FillPriceField fillPrice = new FillPriceField();

    /**
     * This field contains the quantity traded today
     */
    private final VolFilledTodayField volFilledToday = new VolFilledTodayField();

    /**
     * This field contains the activity type
     */
    private final ActivityTypeField activityType = new ActivityTypeField();

    /**
     * This field contains the time when the activity took place
     */
    private final ActivityTimeField activityTime = new ActivityTimeField();

    /**
     * This field will always be blank
     */
    private final OpOrderNumberField opOrderNumber = new OpOrderNumberField();

    /**
     * This field will always be blank
     */
    private final OpBrokerIdField opBrokerId = new OpBrokerIdField();

    /**
     * This field should contain the type of order
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * This field value should be same as that of FillQuantity
     */
    private final NewVolumeField newVolume = new NewVolumeField();

    /**
     * This field should contain one of the following values based on the order entering is on behalf of the broker or a trader
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * This field shall contain the PAN (Permanent Account Number / PAN_EXEMPT) - This field shall be mandatory for all orders (client / participant / PRO orders)
     */
    private final PanField pan = new PanField();

    /**
     * For Algo order this field shall contain the Algo ID issued by the exchange
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * This field should be set to zero while sending the order entry request
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * Flags packed into 1 byte
     */
    private final StAddtnlOrderFlagsField stAddtnlOrderFlags = new StAddtnlOrderFlagsField();

    /**
     * This field contains the number of days for a GTD Order
     */
    private final Gtd gtd = new Gtd();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(responseOrderNumber), List.<Field>of(brokerId), List.<Field>of(traderNum), List.<Field>of(accountNum), List.<Field>of(buySell), List.<Field>of(originalVol), List.<Field>of(disclosedVol), List.<Field>of(remainingVol), List.<Field>of(disclosedVolRemaining), List.<Field>of(price), List.<Field>of(stOrderFlags), List.<Field>of(fillNumber), List.<Field>of(fillQty), List.<Field>of(fillPrice), List.<Field>of(volFilledToday), List.<Field>of(activityType), List.<Field>of(activityTime), List.<Field>of(opOrderNumber), List.<Field>of(opBrokerId), secInfo.fields(), List.<Field>of(bookType), List.<Field>of(newVolume), List.<Field>of(proClient), List.<Field>of(pan), List.<Field>of(algoId), List.<Field>of(lastActivityReference), List.<Field>of(stAddtnlOrderFlags)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Response Order Number
     *
     * @return the ResponseOrderNumber field
     */
    public ResponseOrderNumberField responseOrderNumber() {
        return responseOrderNumber;
    }

    /**
     * This field should contain the trading member ID
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * This field contains the trader’s or user ID
     *
     * @return the TraderNum field
     */
    public TraderNumField traderNum() {
        return traderNum;
    }

    /**
     * This field contains the Account Number or Client code
     *
     * @return the AccountNum field
     */
    public AccountNumField accountNum() {
        return accountNum;
    }

    /**
     * This field should specify whether the order is a buy or sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * This field contains the Original traded volume
     *
     * @return the OriginalVol field
     */
    public OriginalVolField originalVol() {
        return originalVol;
    }

    /**
     * This field should specify the quantity that has to be disclosed to the market
     *
     * @return the DisclosedVol field
     */
    public DisclosedVolField disclosedVol() {
        return disclosedVol;
    }

    /**
     * This field contains the volume remaining after trade(s)
     *
     * @return the RemainingVol field
     */
    public RemainingVolField remainingVol() {
        return remainingVol;
    }

    /**
     * This field contains the disclosed volume remaining from the original disclosed volume after trade(s)
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * This field should contain the price at which the order is placed
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Flags packed into 2 bytes
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * This field should contain the trade number of the trade to be modified
     *
     * @return the FillNumber field
     */
    public FillNumberField fillNumber() {
        return fillNumber;
    }

    /**
     * This field contains the traded volume
     *
     * @return the FillQty field
     */
    public FillQtyField fillQty() {
        return fillQty;
    }

    /**
     * This field should contain the price at which the trade took place
     *
     * @return the FillPrice field
     */
    public FillPriceField fillPrice() {
        return fillPrice;
    }

    /**
     * This field contains the quantity traded today
     *
     * @return the VolFilledToday field
     */
    public VolFilledTodayField volFilledToday() {
        return volFilledToday;
    }

    /**
     * This field contains the activity type
     *
     * @return the ActivityType field
     */
    public ActivityTypeField activityType() {
        return activityType;
    }

    /**
     * This field contains the time when the activity took place
     *
     * @return the ActivityTime field
     */
    public ActivityTimeField activityTime() {
        return activityTime;
    }

    /**
     * This field will always be blank
     *
     * @return the OpOrderNumber field
     */
    public OpOrderNumberField opOrderNumber() {
        return opOrderNumber;
    }

    /**
     * This field will always be blank
     *
     * @return the OpBrokerId field
     */
    public OpBrokerIdField opBrokerId() {
        return opBrokerId;
    }

    /**
     * This field should contain the type of order
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * This field value should be same as that of FillQuantity
     *
     * @return the NewVolume field
     */
    public NewVolumeField newVolume() {
        return newVolume;
    }

    /**
     * This field should contain one of the following values based on the order entering is on behalf of the broker or a trader
     *
     * @return the ProClient field
     */
    public ProClientField proClient() {
        return proClient;
    }

    /**
     * This field shall contain the PAN (Permanent Account Number / PAN_EXEMPT) - This field shall be mandatory for all orders (client / participant / PRO orders)
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * For Algo order this field shall contain the Algo ID issued by the exchange
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * This field should be set to zero while sending the order entry request
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * Flags packed into 1 byte
     *
     * @return the StAddtnlOrderFlags field
     */
    public StAddtnlOrderFlagsField stAddtnlOrderFlags() {
        return stAddtnlOrderFlags;
    }

    /**
     * This field contains the number of days for a GTD Order
     *
     * @return the Gtd record
     */
    public Gtd gtd() {
        return gtd;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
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
        if (!responseOrderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ResponseOrderNumberField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!traderNum.parse(data, cursor)) {
            return false;
        }
        cursor += TraderNumField.BYTE_LENGTH;
        if (!accountNum.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!originalVol.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalVolField.BYTE_LENGTH;
        if (!disclosedVol.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolField.BYTE_LENGTH;
        if (!remainingVol.parse(data, cursor)) {
            return false;
        }
        cursor += RemainingVolField.BYTE_LENGTH;
        if (!disclosedVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolRemainingField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!gtd.parseFrom(data, cursor, end - 132)) {
            return false;
        }
        cursor += gtd.byteLength();
        if (!fillNumber.parse(data, cursor)) {
            return false;
        }
        cursor += FillNumberField.BYTE_LENGTH;
        if (!fillQty.parse(data, cursor)) {
            return false;
        }
        cursor += FillQtyField.BYTE_LENGTH;
        if (!fillPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FillPriceField.BYTE_LENGTH;
        if (!volFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolFilledTodayField.BYTE_LENGTH;
        if (!activityType.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTypeField.BYTE_LENGTH;
        if (!activityTime.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTimeField.BYTE_LENGTH;
        if (!opOrderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OpOrderNumberField.BYTE_LENGTH;
        if (!opBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += OpBrokerIdField.BYTE_LENGTH;
        if (!secInfo.parseFrom(data, cursor, end - 85)) {
            return false;
        }
        cursor += secInfo.byteLength();
        cursor += 1; // padding
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!newVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NewVolumeField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField.BYTE_LENGTH;
        if (!pan.parse(data, cursor)) {
            return false;
        }
        cursor += PanField.BYTE_LENGTH;
        if (!algoId.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoIdField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!lastActivityReference.parse(data, cursor)) {
            return false;
        }
        cursor += LastActivityReferenceField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!stAddtnlOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StAddtnlOrderFlagsField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = responseOrderNumber.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 14) {
            System.arraycopy(buffer, 13, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = traderNum.encode(data, cursor);
        cursor = accountNum.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = originalVol.encode(data, cursor);
        cursor = disclosedVol.encode(data, cursor);
        cursor = remainingVol.encode(data, cursor);
        cursor = disclosedVolRemaining.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = gtd.encode(data, cursor);
        cursor = fillNumber.encode(data, cursor);
        cursor = fillQty.encode(data, cursor);
        cursor = fillPrice.encode(data, cursor);
        cursor = volFilledToday.encode(data, cursor);
        cursor = activityType.encode(data, cursor);
        cursor = activityTime.encode(data, cursor);
        cursor = opOrderNumber.encode(data, cursor);
        cursor = opBrokerId.encode(data, cursor);
        cursor = secInfo.encode(data, cursor);
        if (buffer != null && buffer.length >= 104) {
            System.arraycopy(buffer, 103, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = bookType.encode(data, cursor);
        cursor = newVolume.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = pan.encode(data, cursor);
        cursor = algoId.encode(data, cursor);
        if (buffer != null && buffer.length >= 128) {
            System.arraycopy(buffer, 126, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 137) {
            System.arraycopy(buffer, 136, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = stAddtnlOrderFlags.encode(data, cursor);
        if (buffer != null && buffer.length >= 188) {
            System.arraycopy(buffer, 138, data, cursor, 50); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 50, (byte) 0); // padding
        }
        cursor += 50;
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
        gtd.clear();
        secInfo.clear();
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
        return gtd.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!gtd.isValid()) {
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
            case "ResponseOrderNumber" -> Optional.of(responseOrderNumber);
            case "BrokerId" -> Optional.of(brokerId);
            case "TraderNum" -> Optional.of(traderNum);
            case "AccountNum" -> Optional.of(accountNum);
            case "BuySell" -> Optional.of(buySell);
            case "OriginalVol" -> Optional.of(originalVol);
            case "DisclosedVol" -> Optional.of(disclosedVol);
            case "RemainingVol" -> Optional.of(remainingVol);
            case "DisclosedVolRemaining" -> Optional.of(disclosedVolRemaining);
            case "Price" -> Optional.of(price);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "FillNumber" -> Optional.of(fillNumber);
            case "FillQty" -> Optional.of(fillQty);
            case "FillPrice" -> Optional.of(fillPrice);
            case "VolFilledToday" -> Optional.of(volFilledToday);
            case "ActivityType" -> Optional.of(activityType);
            case "ActivityTime" -> Optional.of(activityTime);
            case "OpOrderNumber" -> Optional.of(opOrderNumber);
            case "OpBrokerId" -> Optional.of(opBrokerId);
            case "BookType" -> Optional.of(bookType);
            case "NewVolume" -> Optional.of(newVolume);
            case "ProClient" -> Optional.of(proClient);
            case "Pan" -> Optional.of(pan);
            case "AlgoId" -> Optional.of(algoId);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            case "StAddtnlOrderFlags" -> Optional.of(stAddtnlOrderFlags);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeConfirmationMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(gtd.diffFields(message.gtd));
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
            builder.append(", ");
            gtd.toFormattedString(builder, options);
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
        gtd.toFormattedString(builder, nested);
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
        if (!(other instanceof TradeConfirmationMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && gtd.equals(message.gtd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, gtd);
    }
}
