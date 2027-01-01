package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.AccountNumberField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.AdditionalOrderFlagsField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BookTypeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BranchIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BrokerIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.BuySellField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.COrdFillerField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.CompetitorPeriodField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.DisclosedVolField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.DisclosedVolRemainingField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.EchoBackField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.EndAlphaField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.EntryDateTimeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.GiveupFlagField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.GoodTillDateField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.LastActivityReferenceField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.LastModifiedField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.MinFillAonField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ModCxlByField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.NnfFieldField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.OpBrokerIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.OpenCloseField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.OrderNumberField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.OrderTypeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ParticipantTypeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.PriceDiffField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.PriceField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ProClientField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.ReasonCodeField2;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.SettlementPeriodField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.SettlorField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.SolicitorPeriodField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.SpreadEntryTimeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.StOrderFlagsField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.StartAlphaField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TokenField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TotalVolRemainingField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TraderIdField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.TriggerPriceField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.VolumeField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields.VolumeFilledTodayField;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.structs.ContractDesc;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.structs.MsSpdLegInfoLeg2;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.structs.MsSpdLegInfoLeg3;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Field;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.PrintOptions;

/**
 * Represents the ThrlOrderCxlConfirmationMessage message from the DropCopy protocol.
 *
 * <p>Confirms the cancellation of a three leg order; Last Modified is the cancellation time, the same as Log Time</p>
 */
public final class ThrlOrderCxlConfirmationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 440;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Thrl Order Cxl Confirmation Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 1, 1, 7, 1, 51, 1, 52, 3, 55, 1, 180, 2, 182, 1, 183, 1, 224, 52, 317, 1, 359, 1, 397, 1, 439, 1 };

    /**
     * Not used
     */
    private final ParticipantTypeField participantType = new ParticipantTypeField();

    /**
     * Not used
     */
    private final CompetitorPeriodField competitorPeriod = new CompetitorPeriodField();

    /**
     * Not used
     */
    private final SolicitorPeriodField solicitorPeriod = new SolicitorPeriodField();

    /**
     * Not used
     */
    private final ModCxlByField modCxlBy = new ModCxlByField();

    /**
     * Not used
     */
    private final ReasonCodeField2 reasonCode = new ReasonCodeField2();

    /**
     * StartAlpha1
     */
    private final StartAlphaField startAlpha = new StartAlphaField();

    /**
     * EndAlpha1
     */
    private final EndAlphaField endAlpha = new EndAlphaField();

    /**
     * Token number of the first leg's contract, or -1 when only the contract descriptor is validated
     */
    private final TokenField token = new TokenField();

    /**
     * Not used
     */
    private final OpBrokerIdField opBrokerId = new OpBrokerIdField();

    /**
     * Set to blank
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Order number assigned to the order
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Trader account number when the order is entered on behalf of a trader, blank for a broker's own order
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Book type, regular lot or special terms
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the first leg is a buy or a sell
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Not used
     */
    private final DisclosedVolField disclosedVol = new DisclosedVolField();

    /**
     * Not used
     */
    private final DisclosedVolRemainingField disclosedVolRemaining = new DisclosedVolRemainingField();

    /**
     * Total quantity remaining from the original quantity after trades
     */
    private final TotalVolRemainingField totalVolRemaining = new TotalVolRemainingField();

    /**
     * Quantity of the order, in multiples of the regular lot
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Not used
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * Not used for a spread order; the order price for a two or three leg order
     */
    private final PriceField price = new PriceField();

    /**
     * Not used
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * Not used
     */
    private final GoodTillDateField goodTillDate = new GoodTillDateField();

    /**
     * Time the order first entered the trading system
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * Not used
     */
    private final MinFillAonField minFillAon = new MinFillAonField();

    /**
     * Time the order was last modified, in seconds from midnight 1 January 1980
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Attributes of the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Branch number the broker belongs to
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * User Id
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * cOrdFiller
     */
    private final COrdFillerField cOrdFiller = new COrdFillerField();

    /**
     * Open or close order indicator
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Id of the participant responsible for settling the trades through the custodians, blank for a broker's own order
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Whether the order is entered on behalf of a client or is the broker's own
     */
    private final ProClientField proClient = new ProClientField();

    /**
     * Number of days in a settlement cycle, currently 10
     */
    private final SettlementPeriodField settlementPeriod = new SettlementPeriodField();

    /**
     * Further attributes of the order
     */
    private final AdditionalOrderFlagsField additionalOrderFlags = new AdditionalOrderFlagsField();

    /**
     * Not used
     */
    private final GiveupFlagField giveupFlag = new GiveupFlagField();

    /**
     * Fifteen digit unique identifier
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Time the order entered the system, stamped at the host end
     */
    private final SpreadEntryTimeField spreadEntryTime = new SpreadEntryTimeField();

    /**
     * Sixteen character echo back field for members, which should carry the Algo Id issued by the exchange; blank for a non algo order
     */
    private final EchoBackField echoBack = new EchoBackField();

    /**
     * Unique value for the activity, currently in nanoseconds
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * Difference between the prices at which leg two and leg one should trade, a multiple of the tick size within the price range, multiplied by 10000 for a contract traded in USD or by 100 for a contract traded in cents; spread orders only
     */
    private final PriceDiffField priceDiff = new PriceDiffField();

    /**
     * CONTRACT_DESC
     */
    private final ContractDesc contractDesc = new ContractDesc();

    /**
     * MS_SPD_LEG_INFO Leg 2
     */
    private final MsSpdLegInfoLeg2 msSpdLegInfoLeg2 = new MsSpdLegInfoLeg2();

    /**
     * MS_SPD_LEG_INFO Leg 3
     */
    private final MsSpdLegInfoLeg3 msSpdLegInfoLeg3 = new MsSpdLegInfoLeg3();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(participantType), List.<Field>of(competitorPeriod), List.<Field>of(solicitorPeriod), List.<Field>of(modCxlBy), List.<Field>of(reasonCode), List.<Field>of(startAlpha), List.<Field>of(endAlpha), List.<Field>of(token), contractDesc.fields(), List.<Field>of(opBrokerId), List.<Field>of(orderType), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySell), List.<Field>of(disclosedVol), List.<Field>of(disclosedVolRemaining), List.<Field>of(totalVolRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(triggerPrice), List.<Field>of(goodTillDate), List.<Field>of(entryDateTime), List.<Field>of(minFillAon), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(traderId), List.<Field>of(brokerId), List.<Field>of(cOrdFiller), List.<Field>of(openClose), List.<Field>of(settlor), List.<Field>of(proClient), List.<Field>of(settlementPeriod), List.<Field>of(additionalOrderFlags), List.<Field>of(giveupFlag), List.<Field>of(nnfField), List.<Field>of(spreadEntryTime), List.<Field>of(echoBack), List.<Field>of(lastActivityReference), List.<Field>of(priceDiff), msSpdLegInfoLeg2.fields(), msSpdLegInfoLeg3.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Not used
     *
     * @return the ParticipantType field
     */
    public ParticipantTypeField participantType() {
        return participantType;
    }

    /**
     * Not used
     *
     * @return the CompetitorPeriod field
     */
    public CompetitorPeriodField competitorPeriod() {
        return competitorPeriod;
    }

    /**
     * Not used
     *
     * @return the SolicitorPeriod field
     */
    public SolicitorPeriodField solicitorPeriod() {
        return solicitorPeriod;
    }

    /**
     * Not used
     *
     * @return the ModCxlBy field
     */
    public ModCxlByField modCxlBy() {
        return modCxlBy;
    }

    /**
     * Not used
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField2 reasonCode() {
        return reasonCode;
    }

    /**
     * StartAlpha1
     *
     * @return the StartAlpha field
     */
    public StartAlphaField startAlpha() {
        return startAlpha;
    }

    /**
     * EndAlpha1
     *
     * @return the EndAlpha field
     */
    public EndAlphaField endAlpha() {
        return endAlpha;
    }

    /**
     * Token number of the first leg's contract, or -1 when only the contract descriptor is validated
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Not used
     *
     * @return the OpBrokerId field
     */
    public OpBrokerIdField opBrokerId() {
        return opBrokerId;
    }

    /**
     * Set to blank
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Order number assigned to the order
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Trader account number when the order is entered on behalf of a trader, blank for a broker's own order
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Book type, regular lot or special terms
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Whether the first leg is a buy or a sell
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * Not used
     *
     * @return the DisclosedVol field
     */
    public DisclosedVolField disclosedVol() {
        return disclosedVol;
    }

    /**
     * Not used
     *
     * @return the DisclosedVolRemaining field
     */
    public DisclosedVolRemainingField disclosedVolRemaining() {
        return disclosedVolRemaining;
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the TotalVolRemaining field
     */
    public TotalVolRemainingField totalVolRemaining() {
        return totalVolRemaining;
    }

    /**
     * Quantity of the order, in multiples of the regular lot
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Not used
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
    }

    /**
     * Not used for a spread order; the order price for a two or three leg order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Not used
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * Not used
     *
     * @return the GoodTillDate field
     */
    public GoodTillDateField goodTillDate() {
        return goodTillDate;
    }

    /**
     * Time the order first entered the trading system
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * Not used
     *
     * @return the MinFillAon field
     */
    public MinFillAonField minFillAon() {
        return minFillAon;
    }

    /**
     * Time the order was last modified, in seconds from midnight 1 January 1980
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
    }

    /**
     * Attributes of the order
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * Branch number the broker belongs to
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * User Id
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Trading member Id
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * cOrdFiller
     *
     * @return the COrdFiller field
     */
    public COrdFillerField cOrdFiller() {
        return cOrdFiller;
    }

    /**
     * Open or close order indicator
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * Id of the participant responsible for settling the trades through the custodians, blank for a broker's own order
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * Whether the order is entered on behalf of a client or is the broker's own
     *
     * @return the ProClient field
     */
    public ProClientField proClient() {
        return proClient;
    }

    /**
     * Number of days in a settlement cycle, currently 10
     *
     * @return the SettlementPeriod field
     */
    public SettlementPeriodField settlementPeriod() {
        return settlementPeriod;
    }

    /**
     * Further attributes of the order
     *
     * @return the AdditionalOrderFlags field
     */
    public AdditionalOrderFlagsField additionalOrderFlags() {
        return additionalOrderFlags;
    }

    /**
     * Not used
     *
     * @return the GiveupFlag field
     */
    public GiveupFlagField giveupFlag() {
        return giveupFlag;
    }

    /**
     * Fifteen digit unique identifier
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Time the order entered the system, stamped at the host end
     *
     * @return the SpreadEntryTime field
     */
    public SpreadEntryTimeField spreadEntryTime() {
        return spreadEntryTime;
    }

    /**
     * Sixteen character echo back field for members, which should carry the Algo Id issued by the exchange; blank for a non algo order
     *
     * @return the EchoBack field
     */
    public EchoBackField echoBack() {
        return echoBack;
    }

    /**
     * Unique value for the activity, currently in nanoseconds
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * Difference between the prices at which leg two and leg one should trade, a multiple of the tick size within the price range, multiplied by 10000 for a contract traded in USD or by 100 for a contract traded in cents; spread orders only
     *
     * @return the PriceDiff field
     */
    public PriceDiffField priceDiff() {
        return priceDiff;
    }

    /**
     * CONTRACT_DESC
     *
     * @return the ContractDesc record
     */
    public ContractDesc contractDesc() {
        return contractDesc;
    }

    /**
     * MS_SPD_LEG_INFO Leg 2
     *
     * @return the MsSpdLegInfoLeg2 record
     */
    public MsSpdLegInfoLeg2 msSpdLegInfoLeg2() {
        return msSpdLegInfoLeg2;
    }

    /**
     * MS_SPD_LEG_INFO Leg 3
     *
     * @return the MsSpdLegInfoLeg3 record
     */
    public MsSpdLegInfoLeg3 msSpdLegInfoLeg3() {
        return msSpdLegInfoLeg3;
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
        if (!participantType.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTypeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!competitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CompetitorPeriodField.BYTE_LENGTH;
        if (!solicitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SolicitorPeriodField.BYTE_LENGTH;
        if (!modCxlBy.parse(data, cursor)) {
            return false;
        }
        cursor += ModCxlByField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField2.BYTE_LENGTH;
        if (!startAlpha.parse(data, cursor)) {
            return false;
        }
        cursor += StartAlphaField.BYTE_LENGTH;
        if (!endAlpha.parse(data, cursor)) {
            return false;
        }
        cursor += EndAlphaField.BYTE_LENGTH;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!contractDesc.parseFrom(data, cursor, end - 394)) {
            return false;
        }
        cursor += contractDesc.byteLength();
        if (!opBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += OpBrokerIdField.BYTE_LENGTH;
        cursor += 5; // padding
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!disclosedVol.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolField.BYTE_LENGTH;
        if (!disclosedVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolRemainingField.BYTE_LENGTH;
        if (!totalVolRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolRemainingField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!volumeFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFilledTodayField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!goodTillDate.parse(data, cursor)) {
            return false;
        }
        cursor += GoodTillDateField.BYTE_LENGTH;
        if (!entryDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += EntryDateTimeField.BYTE_LENGTH;
        if (!minFillAon.parse(data, cursor)) {
            return false;
        }
        cursor += MinFillAonField.BYTE_LENGTH;
        if (!lastModified.parse(data, cursor)) {
            return false;
        }
        cursor += LastModifiedField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!cOrdFiller.parse(data, cursor)) {
            return false;
        }
        cursor += COrdFillerField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!proClient.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientField.BYTE_LENGTH;
        if (!settlementPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPeriodField.BYTE_LENGTH;
        if (!additionalOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalOrderFlagsField.BYTE_LENGTH;
        if (!giveupFlag.parse(data, cursor)) {
            return false;
        }
        cursor += GiveupFlagField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!spreadEntryTime.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadEntryTimeField.BYTE_LENGTH;
        if (!echoBack.parse(data, cursor)) {
            return false;
        }
        cursor += EchoBackField.BYTE_LENGTH;
        if (!lastActivityReference.parse(data, cursor)) {
            return false;
        }
        cursor += LastActivityReferenceField.BYTE_LENGTH;
        cursor += 52; // padding
        if (!priceDiff.parse(data, cursor)) {
            return false;
        }
        cursor += PriceDiffField.BYTE_LENGTH;
        if (!msSpdLegInfoLeg2.parseFrom(data, cursor, end - 80)) {
            return false;
        }
        cursor += msSpdLegInfoLeg2.byteLength();
        return msSpdLegInfoLeg3.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = participantType.encode(data, cursor);
        if (buffer != null && buffer.length >= 2) {
            System.arraycopy(buffer, 1, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = competitorPeriod.encode(data, cursor);
        cursor = solicitorPeriod.encode(data, cursor);
        cursor = modCxlBy.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 7, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = reasonCode.encode(data, cursor);
        cursor = startAlpha.encode(data, cursor);
        cursor = endAlpha.encode(data, cursor);
        cursor = token.encode(data, cursor);
        cursor = contractDesc.encode(data, cursor);
        cursor = opBrokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 51, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
        cursor = orderType.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = disclosedVol.encode(data, cursor);
        cursor = disclosedVolRemaining.encode(data, cursor);
        cursor = totalVolRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = volumeFilledToday.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = goodTillDate.encode(data, cursor);
        cursor = entryDateTime.encode(data, cursor);
        cursor = minFillAon.encode(data, cursor);
        cursor = lastModified.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = cOrdFiller.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = proClient.encode(data, cursor);
        cursor = settlementPeriod.encode(data, cursor);
        cursor = additionalOrderFlags.encode(data, cursor);
        cursor = giveupFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 184) {
            System.arraycopy(buffer, 180, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = nnfField.encode(data, cursor);
        cursor = spreadEntryTime.encode(data, cursor);
        cursor = echoBack.encode(data, cursor);
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 276) {
            System.arraycopy(buffer, 224, data, cursor, 52); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 52, (byte) 0); // padding
        }
        cursor += 52;
        cursor = priceDiff.encode(data, cursor);
        cursor = msSpdLegInfoLeg2.encode(data, cursor);
        cursor = msSpdLegInfoLeg3.encode(data, cursor);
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
        msSpdLegInfoLeg2.clear();
        msSpdLegInfoLeg3.clear();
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
            case "ParticipantType" -> Optional.of(participantType);
            case "CompetitorPeriod" -> Optional.of(competitorPeriod);
            case "SolicitorPeriod" -> Optional.of(solicitorPeriod);
            case "ModCxlBy" -> Optional.of(modCxlBy);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "StartAlpha" -> Optional.of(startAlpha);
            case "EndAlpha" -> Optional.of(endAlpha);
            case "Token" -> Optional.of(token);
            case "OpBrokerId" -> Optional.of(opBrokerId);
            case "OrderType" -> Optional.of(orderType);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySell" -> Optional.of(buySell);
            case "DisclosedVol" -> Optional.of(disclosedVol);
            case "DisclosedVolRemaining" -> Optional.of(disclosedVolRemaining);
            case "TotalVolRemaining" -> Optional.of(totalVolRemaining);
            case "Volume" -> Optional.of(volume);
            case "VolumeFilledToday" -> Optional.of(volumeFilledToday);
            case "Price" -> Optional.of(price);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "GoodTillDate" -> Optional.of(goodTillDate);
            case "EntryDateTime" -> Optional.of(entryDateTime);
            case "MinFillAon" -> Optional.of(minFillAon);
            case "LastModified" -> Optional.of(lastModified);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "BranchId" -> Optional.of(branchId);
            case "TraderId" -> Optional.of(traderId);
            case "BrokerId" -> Optional.of(brokerId);
            case "COrdFiller" -> Optional.of(cOrdFiller);
            case "OpenClose" -> Optional.of(openClose);
            case "Settlor" -> Optional.of(settlor);
            case "ProClient" -> Optional.of(proClient);
            case "SettlementPeriod" -> Optional.of(settlementPeriod);
            case "AdditionalOrderFlags" -> Optional.of(additionalOrderFlags);
            case "GiveupFlag" -> Optional.of(giveupFlag);
            case "NnfField" -> Optional.of(nnfField);
            case "SpreadEntryTime" -> Optional.of(spreadEntryTime);
            case "EchoBack" -> Optional.of(echoBack);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            case "PriceDiff" -> Optional.of(priceDiff);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ThrlOrderCxlConfirmationMessage message)) {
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
        if (!(other instanceof ThrlOrderCxlConfirmationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
